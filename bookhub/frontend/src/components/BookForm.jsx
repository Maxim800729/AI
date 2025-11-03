import React, { useEffect, useState } from 'react'
import { useNavigate, useParams } from 'react-router-dom'
import { api } from '../api'
export default function BookForm(){
  const nav = useNavigate(); const {id} = useParams(); const [m,setM]=useState({title:'',author:'',price:0})
  useEffect(()=>{ if(id) api.get(id).then(setM) }, [id])
  async function submit(e){ e.preventDefault(); if(id) await api.update(id,m); else await api.create(m); nav('/') }
  return (<form className="form" onSubmit={submit}>
    <h2>{id? 'Редактировать':'Добавить'} книгу</h2>
    <label>Название<input value={m.title} onChange={e=>setM({...m,title:e.target.value})} required/></label>
    <label>Автор<input value={m.author} onChange={e=>setM({...m,author:e.target.value})} required/></label>
    <label>Цена<input type="number" step="0.01" value={m.price} onChange={e=>setM({...m,price:+e.target.value})} required/></label>
    <div className="row"><button className="btn primary" type="submit">Сохранить</button>
    <button className="btn" type="button" onClick={()=>nav('/')}>Отмена</button></div>
  </form>)
}
