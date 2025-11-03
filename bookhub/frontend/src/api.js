const BASE = 'http://localhost:8080/api';
async function req(path, options = {}){
  const res = await fetch(BASE + path, { headers: { 'Content-Type': 'application/json' }, ...options });
  if (!res.ok) throw new Error(await res.text());
  return res.status === 204 ? null : res.json();
}
export const api = {
  list: (p={}) => { const params = new URLSearchParams({ page:0,size:10,sort:'id',dir:'asc',q:'', ...p }); return req('/books?'+params.toString()); },
  get: (id) => req('/books/'+id),
  create: (d) => req('/books', { method:'POST', body: JSON.stringify(d) }),
  update: (id,d) => req('/books/'+id, { method:'PUT', body: JSON.stringify(d) }),
  remove: (id) => req('/books/'+id, { method:'DELETE' })
}
