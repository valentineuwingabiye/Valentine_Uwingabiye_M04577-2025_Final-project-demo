import React, {useEffect, useState} from "react";
import API from "../api";

function BorrowBtn({book}) {
  const borrow = async () => {
    const memberId = prompt("Member ID:");
    const librarianId = prompt("Librarian ID (optional):");
    const url = `/borrows/borrow?memberId=${memberId}&bookId=${book.bookId}${librarianId?`&librarianId=${librarianId}`:""}`;
    const res = await API.post(url);
    if (res.status===201) alert("Borrowed");
    else alert(res.data?.error || "Error");
  };
  const reserve = async ()=> {
    const memberId = prompt("Member ID:");
    const res = await API.post(`/borrows/reserve?memberId=${memberId}&bookId=${book.bookId}`);
    if (res.status===201) alert("Reserved"); else alert(res.data?.error || "Error");
  };
  return (
    <>
      <button onClick={borrow} disabled={book.copiesAvailable<=0}>Borrow</button>
      <button onClick={reserve}>Reserve</button>
    </>
  );
}

export default function BookList(){
  const [books,setBooks]=useState([]);
  useEffect(()=>{ API.get("/books").then(r=>setBooks(r.data)); },[]);
  return (
    <div>
      <h3>Books</h3>
      <ul>
      {books.map(b => (
        <li key={b.bookId}>
          <b>{b.title}</b> ({b.author}) - copies: {b.copiesAvailable} <BorrowBtn book={b}/>
        </li>
      ))}
      </ul>
    </div>
  );
}