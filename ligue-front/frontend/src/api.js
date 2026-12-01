const JSON_H = { 'Content-Type': 'application/json' };

async function parse(r) {
  if (!r.ok) throw new Error(`Erreur ${r.status}`);
  const t = await r.text();
  return t ? JSON.parse(t) : null;
}

export const api = {
  list: (p) => fetch(p).then(parse),
  create: (p, body) => fetch(p, { method: 'POST', headers: JSON_H, body: JSON.stringify(body) }).then(parse),
  update: (p, id, body) => fetch(`${p}/${id}`, { method: 'PUT', headers: JSON_H, body: JSON.stringify(body) }).then(parse),
  remove: (p, id) => fetch(`${p}/${id}`, { method: 'DELETE' }).then(parse),
  put: (url) => fetch(url, { method: 'PUT' }).then(parse),
};
