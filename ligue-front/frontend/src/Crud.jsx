import { useMemo, useState } from 'react';
import { api } from './api';
import { RES, fmtDate, refLabel } from './resources';

export const Cards = ({ y = 0, r = 0 }) => (
  <span className="cards">
    <i className="card y" aria-hidden /> <b>{y}</b>
    <i className="card r" aria-hidden /> <b>{r}</b>
    <span className="sr">{y} jaune(s), {r} rouge(s)</span>
  </span>
);

function cell(f, row, data) {
  const v = row[f.n];
  if (f.t === 'ref') return refLabel(f.ref, v, data);
  if (f.t === 'bool') return v ? <span className="tag">Suspendu</span> : '';
  if (f.t === 'datetime') return fmtDate(v, true);
  if (f.t === 'date') return fmtDate(v);
  return v ?? '';
}

export default function Crud({ k, data, reload }) {
  const R = RES[k];
  const [q, setQ] = useState('');
  const [edit, setEdit] = useState(null); // null | {} | row
  const [err, setErr] = useState('');

  // Joueurs : les deux colonnes de cartons sont fusionnées en une seule.
  const cols = R.fields.filter((f) => f.t !== 'textarea' && f.card !== 'r');
  const rows = useMemo(() => {
    const s = q.trim().toLowerCase();
    const all = [...data[k]].sort((a, b) => a[R.id] - b[R.id]);
    if (!s) return all;
    return all.filter((r) =>
      R.fields.map((f) => String(f.t === 'ref' ? refLabel(f.ref, r[f.n], data) : r[f.n] ?? '')).join(' ').toLowerCase().includes(s));
  }, [q, data, k, R]);

  async function remove(row) {
    if (!confirm(`Supprimer ${R.label(row, data)} ?`)) return;
    try { await api.remove(R.path, row[R.id]); await reload(); } catch (e) { setErr(e.message); }
  }
  async function bump(row, kind) {
    const field = kind === 'jaunes' ? 'nbCartonsJaunnes' : 'nbCartonsRouges';
    try { await api.put(`${R.path}/${row[R.id]}/cartons-${kind}/${(row[field] || 0) + 1}`); await reload(); }
    catch (e) { setErr(e.message); }
  }

  return (
    <>
      <header className="head">
        <h1>{R.title}</h1>
        <input type="search" placeholder="Rechercher" value={q} onChange={(e) => setQ(e.target.value)} aria-label="Rechercher" />
        <button className="btn" onClick={() => setEdit({})}>Ajouter {R.one}</button>
      </header>
      {err && <div className="banner" role="alert">{err}<button className="btn ghost" onClick={() => setErr('')}>Fermer</button></div>}
      <div className="tablewrap">
        <table>
          <thead><tr>{cols.map((f) => <th key={f.n}>{f.card === 'y' ? 'Cartons' : f.l}</th>)}<th /></tr></thead>
          <tbody>
            {rows.map((row) => (
              <tr key={row[R.id]}>
                {cols.map((f) => (
                  <td key={f.n}>
                    {f.card === 'y' ? <Cards y={row.nbCartonsJaunnes} r={row.nbCartonsRouges} /> : cell(f, row, data)}
                  </td>
                ))}
                <td className="act">
                  {k === 'joueurs' && <>
                    <button className="btn ghost sm" onClick={() => bump(row, 'jaunes')} title="Ajouter un carton jaune">+ jaune</button>
                    <button className="btn ghost sm" onClick={() => bump(row, 'rouges')} title="Ajouter un carton rouge">+ rouge</button>
                  </>}
                  <button className="btn ghost sm" onClick={() => setEdit(row)}>Modifier</button>
                  <button className="btn ghost sm danger" onClick={() => remove(row)}>Supprimer</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
        {rows.length === 0 && <p className="empty">{q ? 'Aucun résultat pour cette recherche.' : `Aucune donnée. Ajoutez ${R.one} pour commencer.`}</p>}
      </div>
      {edit && <Form k={k} row={edit} data={data} onClose={() => setEdit(null)} onSaved={async () => { setEdit(null); await reload(); }} />}
    </>
  );
}

function Form({ k, row, data, onClose, onSaved }) {
  const R = RES[k];
  const isNew = row[R.id] === undefined;
  const [v, setV] = useState(() => Object.fromEntries(R.fields.map((f) => {
    let x = row[f.n] ?? f.def ?? '';
    if (f.t === 'datetime' && x) x = String(x).slice(0, 16);
    return [f.n, x];
  })));
  const [err, setErr] = useState('');
  const [busy, setBusy] = useState(false);

  async function submit(e) {
    e.preventDefault();
    const body = {};
    R.fields.forEach((f) => {
      const x = v[f.n];
      body[f.n] = f.t === 'number' || f.t === 'ref' ? Number(x) : f.t === 'bool' ? !!x : x;
    });
    setBusy(true);
    try {
      const res = isNew ? await api.create(R.path, body) : await api.update(R.path, row[R.id], body);
      if (res === false) throw new Error('Le service a refusé l’enregistrement.');
      await onSaved();
    } catch (e2) { setErr(e2.message); setBusy(false); }
  }

  return (
    <div className="scrim" onMouseDown={(e) => e.target === e.currentTarget && onClose()}>
      <form className="drawer" onSubmit={submit}>
        <h2>{isNew ? `Ajouter ${R.one}` : `Modifier ${R.label(row, data)}`}</h2>
        {R.fields.map((f) => (
          <label key={f.n} className={f.t === 'bool' ? 'check' : ''}>
            <span>{f.l}</span>
            {f.t === 'ref' ? (
              <select required={f.req} value={v[f.n]} onChange={(e) => setV({ ...v, [f.n]: e.target.value })}>
                <option value="" disabled>Choisir…</option>
                {data[f.ref].map((o) => <option key={o[RES[f.ref].id]} value={o[RES[f.ref].id]}>{RES[f.ref].label(o, data)}</option>)}
              </select>
            ) : f.t === 'bool' ? (
              <input type="checkbox" checked={!!v[f.n]} onChange={(e) => setV({ ...v, [f.n]: e.target.checked })} />
            ) : f.t === 'textarea' ? (
              <textarea rows="3" value={v[f.n]} onChange={(e) => setV({ ...v, [f.n]: e.target.value })} />
            ) : (
              <input
                type={f.t === 'datetime' ? 'datetime-local' : f.t} min={f.t === 'number' ? 0 : undefined}
                required={f.req} placeholder={f.ph} value={v[f.n]}
                onChange={(e) => setV({ ...v, [f.n]: e.target.value })}
              />
            )}
          </label>
        ))}
        {err && <p className="formerr" role="alert">{err}</p>}
        <div className="formact">
          <button type="button" className="btn ghost" onClick={onClose}>Annuler</button>
          <button className="btn" disabled={busy}>{isNew ? 'Ajouter' : 'Enregistrer'}</button>
        </div>
      </form>
    </div>
  );
}
