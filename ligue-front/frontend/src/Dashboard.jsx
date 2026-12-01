import { Cards } from './Crud';
import { fmtDate } from './resources';

export default function Dashboard({ data }) {
  const nm = (id) => data.equipes.find((e) => e.id === id)?.nom ?? `#${id}`;
  const matchs = [...data.matchs].sort((a, b) => new Date(b.date) - new Date(a.date)).slice(0, 6);
  const suspendus = data.joueurs.filter((j) => j.suspendu);
  const sanctions = [...data.sanctions].sort((a, b) => new Date(b.sanctionDate) - new Date(a.sanctionDate)).slice(0, 5);
  const joueur = (id) => { const j = data.joueurs.find((x) => x.idJoueur === id); return j ? `${j.prenomJoueur} ${j.nomJoueur}` : `#${id}`; };

  return (
    <>
      <header className="head"><h1>Feuille de match</h1></header>
      <p className="lead">
        {data.ligues.length} ligue(s), {data.equipes.length} équipe(s) et {data.joueurs.length} joueur(s) suivis.
        {' '}{suspendus.length} joueur(s) suspendu(s) à ce jour.
      </p>
      <div className="grid">
        <section>
          <h2>Derniers matchs</h2>
          {matchs.length === 0 && <p className="empty">Aucun match enregistré.</p>}
          {matchs.map((m) => (
            <div className="fixture" key={m.idMatch}>
              <span className="home">{nm(m.equipe1Id)}</span>
              <strong className="score">{m.score || 'à jouer'}</strong>
              <span className="away">{nm(m.equipe2Id)}</span>
              <time>{fmtDate(m.date, true)}</time>
            </div>
          ))}
        </section>
        <section>
          <h2>Joueurs suspendus</h2>
          {suspendus.length === 0 && <p className="empty">Aucune suspension en cours.</p>}
          {suspendus.map((j) => (
            <div className="line" key={j.idJoueur}>
              <span>{j.prenomJoueur} {j.nomJoueur}<small>{nm(j.equipeId)}</small></span>
              <Cards y={j.nbCartonsJaunnes} r={j.nbCartonsRouges} />
            </div>
          ))}
          <h2 className="gap">Dernières sanctions</h2>
          {sanctions.length === 0 && <p className="empty">Aucune sanction enregistrée.</p>}
          {sanctions.map((s) => (
            <div className="line" key={s.idSanction}>
              <span>{joueur(s.idJoueur)}<small>{s.sanctionType}{s.sanctionDuree ? `, ${s.sanctionDuree}` : ''}</small></span>
              <time>{fmtDate(s.sanctionDate)}</time>
            </div>
          ))}
        </section>
      </div>
    </>
  );
}
