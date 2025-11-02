import React, { useEffect, useState } from "react";
import API from "../api";

export default function LibrarianPage() {
  const [librarians, setLibrarians] = useState([]);
  const [form, setForm] = useState({
    librarianId: "",
    name: "",
    username: "",
    email: "",
    password: "",
    role: "staff"
  });

  const loadData = async () => {
    try {
      const res = await API.get("/librarians");
      setLibrarians(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  useEffect(() => { loadData(); }, []);

  const saveLibrarian = async (e) => {
    e.preventDefault();
    if (!form.name || !form.username || !form.email || (!form.password && !form.librarianId)) {
      return alert("Fill required fields");
    }

    const payload = {
      name: form.name,
      username: form.username,
      email: form.email,
      password: form.password,
      role: form.role
    };

    try {
      if (form.librarianId) await API.put(`/librarians/${form.librarianId}`, payload);
      else await API.post("/librarians/register", payload);

      setForm({ librarianId: "", name: "", username: "", email: "", password: "", role: "staff" });
      loadData();
    } catch (err) { console.error(err); }
  };

  const editLibrarian = (l) => setForm({
    librarianId: l.librarianId,
    name: l.name,
    username: l.username,
    email: l.email,
    password: "",
    role: l.role
  });

  const deleteLibrarian = async (id) => {
    if (window.confirm("Delete this librarian?")) {
      await API.delete(`/librarians/${id}`);
      loadData();
    }
  };

  return (
    <div>
      <h3>Librarian Form</h3>
      <form onSubmit={saveLibrarian} className="mb-4">
        <input placeholder="Name" value={form.name} onChange={e => setForm({ ...form, name: e.target.value })} className="form-control mb-2" required/>
        <input placeholder="Username" value={form.username} onChange={e => setForm({ ...form, username: e.target.value })} className="form-control mb-2" required/>
        <input placeholder="Email" value={form.email} onChange={e => setForm({ ...form, email: e.target.value })} className="form-control mb-2" required/>
        <input placeholder="Password" type="password" value={form.password} onChange={e => setForm({ ...form, password: e.target.value })} className="form-control mb-2" />
        <select value={form.role} onChange={e => setForm({ ...form, role: e.target.value })} className="form-control mb-2">
          <option value="admin">Admin</option>
          <option value="staff">Staff</option>
        </select>
        <button className="btn btn-primary">{form.librarianId ? "Update" : "Create"} Librarian</button>
      </form>

      
        <tbody>
          {librarians.map(l => (
            <tr key={l.librarianId}>
              <td>{l.librarianId}</td>
              <td>{l.name}</td>
              <td>{l.username}</td>
              <td>{l.email}</td>
              <td>{l.role}</td>
              <td>
                <button className="btn btn-sm btn-info me-2" onClick={() => editLibrarian(l)}>Edit</button>
                <button className="btn btn-sm btn-danger" onClick={() => deleteLibrarian(l.librarianId)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      
    </div>
  );
}
