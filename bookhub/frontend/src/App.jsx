import React from 'react'
import { Routes, Route, Link } from 'react-router-dom'
import BookList from './components/BookList.jsx'
import BookForm from './components/BookForm.jsx'
export default function App(){
  return (<div className="container">
    <header className="bar">
      <h1>BookHub</h1>
      <nav>
        <Link to="/">Список</Link>
        <Link to="/new">Добавить</Link>
        <a href="http://localhost:8080/swagger-ui/index.html" target="_blank">Swagger</a>
      </nav>
    </header>
    <Routes>
      <Route path="/" element={<BookList/>} />
      <Route path="/new" element={<BookForm/>} />
      <Route path="/edit/:id" element={<BookForm/>} />
    </Routes>
  </div>)
}
