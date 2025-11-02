import React, { useEffect, useState } from "react";
import API from "../api";

export default function BorrowPage() {
  const [borrows, setBorrows] = useState([]);
  const [members, setMembers] = useState([]);
  const [books, setBooks] = useState([]);
  const [form, setForm] = useState({
    borrowId: "",
    memberId: "",
    bookId: "",
    librarianId: "",
    dueDate: ""
  });

  const loadData = async () => {
    try {
      const bRes = await API.get("/borrows");
      setBorrows(bRes.data);
      const mRes = await API.get("/members");
      setMembers(mRes.data);
      const bookRes = await API.get("/books");
      setBooks(bookRes.data);
    } catch (err) { console.error(err); }
  };

  useEffect(() => { loadData(); }, []);

  const saveBorrow = async (e) => {
    e.preventDefault();
    if (!form.memberId || !form.bookId) return alert("Select member and book");

    const payload = {
      memberId: Number(form.memberId),
      bookId: Number(form.bookId),
      librarianId: form.librarianId ? Number(form.librarianId) : null,
      dueDate: form.dueDate
    };

    try {
      if (form.borrowId) await API.put(`/borrows/${form.borrowId}`, payload);
      else await API.post("/borrows/borrow", payload);

      setForm({ borrowId: "", memberId: "", bookId: "", librarianId: "", dueDate: "" });
      loadData();
    } catch (err) { console.error(err); }
  };

  const editBorrow = (b) => setForm({
    borrowId: b.borrowId,
    memberId: b.member?.memberId || "",
    bookId: b.book?.bookId || "",
    librarianId: b.librarianId || "",
    dueDate: b.dueDate || ""
  });

  const deleteBorrow = async (id) => {
    if(window.confirm("Delete this borrow record?")) {
      await API.delete(`/borrows/${id}`);
      loadData();
    }
  };

  return (
    <div>
      <h3>Borrow Form</h3>
      <form onSubmit={saveBorrow} className="mb-4">
        <select value={form.memberId} onChange={e => setForm({...form, memberId:e.target.value})} className="form-control mb-2" required>
          <option value="">Select Member</option>
          {members.map(m => <option key={m.memberId} value={m.memberId}>{m.fullName}</option>)}
        </select>

        <select value={form.bookId} onChange={e => setForm({...form, bookId:e.target.value})} className="form-control mb-2" required>
          <option value="">Select Book</option>
          {books.map(b => <option key={b.bookId} value={b.bookId}>{b.title}</option>)}
        </select>

        <input placeholder="Librarian ID" value={form.librarianId} onChange={e => setForm({...form, librarianId:e.target.value})} className="form-control mb-2"/>
        <input type="date" value={form.dueDate} onChange={e => setForm({...form, dueDate:e.target.value})} className="form-control mb-2"/>

        <button className="btn btn-primary">{form.borrowId ? "Update" : "Borrow"} Book</button>
      </form>

      <h4>All Borrows</h4>
      <table className="table table-bordered">
        <thead>
          <tr>
            <th>ID</th>
            <th>Book</th>
            <th>Member</th>
            <th>Borrow Date</th>
            <th>Due Date</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {borrows.map(b => (
            <tr key={b.borrowId}>
              <td>{b.borrowId}</td>
              <td>{b.book?.title}</td>
              <td>{b.member?.fullName}</td>
              <td>{b.borrowDate}</td>
              <td>{b.dueDate}</td>
              <td>{b.status}</td>
              <td>
                <button className="btn btn-sm btn-info me-2" onClick={() => editBorrow(b)}>Edit</button>
                <button className="btn btn-sm btn-danger" onClick={() => deleteBorrow(b.borrowId)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
