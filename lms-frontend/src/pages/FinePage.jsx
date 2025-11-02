import React, { useEffect, useState } from "react";
import API from "../api";

export default function FinePage() {
  const [fines, setFines] = useState([]);
  const [members, setMembers] = useState([]);
  const [borrows, setBorrows] = useState([]);
  const [form, setForm] = useState({
    fineId: "",
    borrowId: "",
    memberId: "",
    librarianId: "",
    amount: "",
    fineDate: "",
    status: "unpaid"
  });

  const loadData = async () => {
    try {
      const [fRes, mRes, bRes] = await Promise.all([
        API.get("/fines"),
        API.get("/members"),
        API.get("/borrows")
      ]);
      setFines(fRes.data);
      setMembers(mRes.data);
      setBorrows(bRes.data);
    } catch (err) { console.error(err); }
  };

  useEffect(() => { loadData(); }, []);

  const saveFine = async (e) => {
    e.preventDefault();
    if (!form.borrowId || !form.memberId) return alert("Select borrow and member");

    const payload = {
      borrow: { borrowId: Number(form.borrowId) },
      member: { memberId: Number(form.memberId) },
      librarianId: form.librarianId ? Number(form.librarianId) : null,
      amount: Number(form.amount),
      fineDate: form.fineDate,
      status: form.status
    };

    try {
      if (form.fineId) await API.put(`/fines/${form.fineId}`, payload);
      else await API.post("/fines", payload);

      setForm({ fineId: "", borrowId: "", memberId: "", librarianId: "", amount: "", fineDate: "", status: "unpaid" });
      loadData();
    } catch (err) { console.error(err); }
  };

  const editFine = (f) => setForm({
    fineId: f.fineId,
    borrowId: f.borrow?.borrowId || "",
    memberId: f.member?.memberId || "",
    librarianId: f.librarianId || "",
    amount: f.amount || "",
    fineDate: f.fineDate || "",
    status: f.status || "unpaid"
  });

  const deleteFine = async (id) => {
    if(window.confirm("Delete this fine?")) {
      await API.delete(`/fines/${id}`);
      loadData();
    }
  };

  return (
    <div>
      <h3>Fine Form</h3>
      <form onSubmit={saveFine} className="mb-4">
        <select value={form.borrowId} onChange={e => setForm({...form, borrowId:e.target.value})} className="form-control mb-2" required>
          <option value="">Select Borrow</option>
          {borrows.map(b => <option key={b.borrowId} value={b.borrowId}>{b.book?.title} ({b.member?.fullName})</option>)}
        </select>

        <select value={form.memberId} onChange={e => setForm({...form, memberId:e.target.value})} className="form-control mb-2" required>
          <option value="">Select Member</option>
          {members.map(m => <option key={m.memberId} value={m.memberId}>{m.fullName}</option>)}
        </select>

        <input placeholder="Amount" value={form.amount} onChange={e => setForm({...form, amount:e.target.value})} className="form-control mb-2"/>
        <input placeholder="Librarian ID" value={form.librarianId} onChange={e => setForm({...form, librarianId:e.target.value})} className="form-control mb-2"/>
        <input type="date" value={form.fineDate} onChange={e => setForm({...form, fineDate:e.target.value})} className="form-control mb-2"/>
        <select value={form.status} onChange={e => setForm({...form, status:e.target.value})} className="form-control mb-2">
          <option value="unpaid">Unpaid</option>
          <option value="paid">Paid</option>
        </select>

        <button className="btn btn-primary">{form.fineId ? "Update" : "Create"} Fine</button>
      </form>

      <h4>All Fines</h4>
      <table className="table table-bordered">
        <thead>
          <tr>
            <th>ID</th>
            <th>Borrow</th>
            <th>Member</th>
            <th>Amount</th>
            <th>Date</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {fines.map(f => (
            <tr key={f.fineId}>
              <td>{f.fineId}</td>
              <td>{f.borrow?.book?.title}</td>
              <td>{f.member?.fullName}</td>
              <td>{f.amount}</td>
              <td>{f.fineDate}</td>
              <td>{f.status}</td>
              <td>
                <button className="btn btn-sm btn-info me-2" onClick={() => editFine(f)}>Edit</button>
                <button className="btn btn-sm btn-danger" onClick={() => deleteFine(f.fineId)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
