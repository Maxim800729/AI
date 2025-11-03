import React, { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { api } from '../api'
export default function BookList(){
  const [q,setQ]=useState(''), [page,setPage]=useState(0), [size,setSize]=useState(10)
  const [data,setData]=useState({content:[], totalPages:0})
  async function load(){ setData(await api.list({q,page,size})) }
  useEffect(()=>{ load() }, [q,page,size])
  async function del(id){ if(!confirm('Удалить #'+id+'?')) return; await api.remove(id); load() }
  return (<>
    <div className="toolbar">
      <input placeholder="Поиск..." value={q} onChange={e=>{setPage(0);setQ(e.target.value)}} />
      <select value={size} onChange={e=>{setPage(0);setSize(+e.target.value)}}><option>5</option><option>10</option><option>20</option></select>
    </div>
    <table className="grid"><thead><tr><th>ID</th><th>Название</th><th>Автор</th><th>Цена</th><th/></tr></thead>
      <tbody>{data.content.map(b=>(<tr key={b.id}><td>{b.id}</td><td>{b.title}</td><td>{b.author}</td><td>{b.price}</td>
        <td className="actions"><Link className="btn" to={`/edit/${b.id}`}>Edit</Link><button className="btn danger" onClick={()=>del(b.id)}>Delete</button></td></tr>))}</tbody>
    </table>
    <div className="pager">{Array.from({length:data.totalPages},(_,i)=>(<button key={i} onClick={()=>setPage(i)} className={i===page?'active':''}>{i+1}</button>))}</div>
  </>)
}
