import React, { useEffect, useState } from "react";
import API from "../api";

export default function BookPage() {
  const [books, setBooks] = useState([]);
  const [librarians, setLibrarians] = useState([]);
  const [form, setForm] = useState({
    bookId: "",
    title: "",
    author: "",
    publisher: "",
    category: "",
    isbn: "",
    yearPublished: "",
    copiesAvailable: "",
    librarianId: ""
  });

  const loadData = async () => {
    try {
      const bRes = await API.get("/books");
      setBooks(bRes.data);
      const lRes = await API.get("/librarians");
      setLibrarians(lRes.data);
    } catch (err) { console.error(err); }
  };

  useEffect(() => { loadData(); }, []);

  const saveBook = async (e) => {
    e.preventDefault();
    const payload = { ...form, librarianId: Number(form.librarianId) };
    try {
      if (form.bookId) await API.put(`/books/${form.bookId}`, payload);
      else await API.post("/books", payload);

      setForm({ bookId: "", title: "", author: "", publisher: "", category: "", isbn: "", yearPublished: "", copiesAvailable: "", librarianId: "" });
      loadData();
    } catch (err) { console.error(err); }
  };

  const editBook = (b) => setForm({ ...b, librarianId: b.librarianId || "" });
  const deleteBook = async (id) => { if(window.confirm("Delete this book?")) { await API.delete(`/books/${id}`); loadData(); } };

  return (
    <div>
      <h3>Book Form</h3>
      <form onSubmit={saveBook} className="mb-4">
        <input placeholder="Title" value={form.title} onChange={e => setForm({...form, title:e.target.value})} className="form-control mb-2" required/>
        <input placeholder="Author" value={form.author} onChange={e => setForm({...form, author:e.target.value})} className="form-control mb-2" required/>
        <input placeholder="Publisher" value={form.publisher} onChange={e => setForm({...form, publisher:e.target.value})} className="form-control mb-2"/>
        <input placeholder="Category" value={form.category} onChange={e => setForm({...form, category:e.target.value})} className="form-control mb-2"/>
        <input placeholder="ISBN" value={form.isbn} onChange={e => setForm({...form, isbn:e.target.value})} className="form-control mb-2" required/>
        <input type="number" placeholder="Year Published" value={form.yearPublished} onChange={e => setForm({...form, yearPublished:e.target.value})} className="form-control mb-2"/>
        <input type="number" placeholder="Copies" value={form.copiesAvailable} onChange={e => setForm({...form, copiesAvailable:e.target.value})} className="form-control mb-2"/>
        <select value={form.librarianId} onChange={e => setForm({...form, librarianId:e.target.value})} className="form-control mb-2">
          <option value="">Select Librarian</option>
          {librarians.map(l => <option key={l.librarianId} value={l.librarianId}>{l.name}</option>)}
        </select>
        <button className="btn btn-primary">{form.bookId ? "Update" : "Create"} Book</button>
      </form>

      <h4>All Books</h4>
      <table className="table table-bordered">
        <thead><tr><th>ID</th><th>Title</th><th>Author</th><th>Publisher</th><th>Category</th><th>ISBN</th><th>Copies</th><th>Librarian</th><th>Actions</th></tr></thead>
        <tbody>
          {books.map(b => (
            <tr key={b.bookId}>
              <td>{b.bookId}</td>
              <td>{b.title}</td>
              <td>{b.author}</td>
              <td>{b.publisher}</td>
              <td>{b.category}</td>
              <td>{b.isbn}</td>
              <td>{b.copiesAvailable}</td>
              <td>{b.librarianId}</td>
              <td>
                <button className="btn btn-sm btn-info me-2" onClick={() => editBook(b)}>Edit</button>
                <button className="btn btn-sm btn-danger" onClick={() => deleteBook(b.bookId)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
