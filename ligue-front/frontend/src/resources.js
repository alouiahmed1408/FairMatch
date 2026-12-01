// Description des 5 microservices, d'après les entités et contrôleurs Spring.
export const fmtDate = (v, withTime) => {
  if (!v) return '';
  const d = new Date(v);
  if (isNaN(d)) return v;
  return d.toLocaleDateString('fr-FR', withTime
    ? { day: '2-digit', month: 'short', year: 'numeric', hour: '2-digit', minute: '2-digit' }
    : { day: '2-digit', month: 'short', year: 'numeric' });
};

export const RES = {
  ligues: {
    path: '/api1/ligues', id: 'id', title: 'Ligues', one: 'une ligue',
    fields: [
      { n: 'name', l: 'Nom', t: 'text', req: true },
      { n: 'saison', l: 'Saison', t: 'text', ph: '2026/2027' },
    ],
    label: (r) => r.name,
  },
  equipes: {
    path: '/api2/equipes', id: 'id', title: 'Équipes', one: 'une équipe',
    fields: [
      { n: 'nom', l: 'Nom', t: 'text', req: true },
      { n: 'ville', l: 'Ville', t: 'text' },
      { n: 'idLigue', l: 'Ligue', t: 'ref', ref: 'ligues', req: true },
    ],
    label: (r) => r.nom,
  },
  joueurs: {
    path: '/api3/joueurs', id: 'idJoueur', title: 'Joueurs', one: 'un joueur',
    fields: [
      { n: 'prenomJoueur', l: 'Prénom', t: 'text', req: true },
      { n: 'nomJoueur', l: 'Nom', t: 'text', req: true },
      { n: 'equipeId', l: 'Équipe', t: 'ref', ref: 'equipes', req: true },
      { n: 'nbCartonsJaunnes', l: 'Cartons jaunes', t: 'number', card: 'y', def: 0 },
      { n: 'nbCartonsRouges', l: 'Cartons rouges', t: 'number', card: 'r', def: 0 },
      { n: 'suspendu', l: 'Suspendu', t: 'bool', def: false },
    ],
    label: (r) => `${r.prenomJoueur} ${r.nomJoueur}`,
  },
  matchs: {
    path: '/api4/matchs', id: 'idMatch', title: 'Matchs', one: 'un match',
    fields: [
      { n: 'date', l: 'Date et heure', t: 'datetime', req: true },
      { n: 'equipe1Id', l: 'Équipe à domicile', t: 'ref', ref: 'equipes', req: true },
      { n: 'equipe2Id', l: 'Équipe visiteuse', t: 'ref', ref: 'equipes', req: true },
      { n: 'score', l: 'Score', t: 'text', ph: '2-1' },
    ],
    label: (r, d) => {
      const nm = (id) => d.equipes.find((e) => e.id === id)?.nom ?? `#${id}`;
      return `${nm(r.equipe1Id)} – ${nm(r.equipe2Id)}, ${fmtDate(r.date)}`;
    },
  },
  sanctions: {
    path: '/api5/sanctions', id: 'idSanction', title: 'Sanctions', one: 'une sanction',
    fields: [
      { n: 'idJoueur', l: 'Joueur', t: 'ref', ref: 'joueurs', req: true },
      { n: 'idMatche', l: 'Match', t: 'ref', ref: 'matchs', req: true },
      { n: 'sanctionType', l: 'Type', t: 'text', req: true, ph: 'Avertissement, suspension…' },
      { n: 'sanctionDuree', l: 'Durée', t: 'text', ph: '3 matchs' },
      { n: 'sanctionDate', l: 'Date', t: 'date', req: true },
      { n: 'sanctionDescription', l: 'Description', t: 'textarea' },
    ],
    label: (r) => r.sanctionType,
  },
};

export const KEYS = Object.keys(RES);

export const refLabel = (key, id, data) => {
  const row = data[key].find((x) => x[RES[key].id] === id);
  return row ? RES[key].label(row, data) : `#${id}`;
};
