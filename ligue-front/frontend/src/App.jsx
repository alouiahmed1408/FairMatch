import { useCallback, useEffect, useState } from 'react';
import { api } from './api';
import { KEYS, RES } from './resources';
import Crud from './Crud';
import Dashboard from './Dashboard';

const EMPTY = Object.fromEntries(KEYS.map((k) => [k, []]));

export default function App() {
  const [page, setPage] = useState(location.hash.slice(1) || 'accueil');
  const [data, setData] = useState(EMPTY);
  const [down, setDown] = useState([]);
  const [loading, setLoading] = useState(true);

  const reload = useCallback(async () => {
    const res = await Promise.allSettled(KEYS.map((k) => api.list(RES[k].path)));
    const next = {}, failed = [];
    res.forEach((r, i) => {
      if (r.status === 'fulfilled') next[KEYS[i]] = r.value || [];
      else { next[KEYS[i]] = []; failed.push(RES[KEYS[i]].title); }
    });
    setData(next); setDown(failed); setLoading(false);
  }, []);

  useEffect(() => { reload(); }, [reload]);
  useEffect(() => {
    const h = () => setPage(location.hash.slice(1) || 'accueil');
    addEventListener('hashchange', h);
    return () => removeEventListener('hashchange', h);
  }, []);

  return (
    <div className="shell">
      <nav className="side" aria-label="Navigation principale">
        <a className="brand" href="#accueil">Ligue<small>Gestion des compétitions</small></a>
        <a href="#accueil" aria-current={page === 'accueil' ? 'page' : undefined}>Accueil</a>
        {KEYS.map((k) => (
          <a key={k} href={`#${k}`} aria-current={page === k ? 'page' : undefined}>
            {RES[k].title}<span className="count">{data[k].length}</span>
          </a>
        ))}
      </nav>
      <main className="main">
        {down.length > 0 && !loading && (
          <div className="banner" role="alert">
            {down.length === KEYS.length
              ? 'Aucun service ne répond. Démarrez ServiceRegistry (8765), les 5 services, puis apiGateway (9990).'
              : `Service indisponible : ${down.join(', ')}. Vérifiez qu’il est enregistré dans Eureka.`}
            <button className="btn ghost" onClick={reload}>Réessayer</button>
          </div>
        )}
        {page === 'accueil' || !RES[page]
          ? <Dashboard data={data} />
          : <Crud key={page} k={page} data={data} reload={reload} />}
      </main>
    </div>
  );
}
