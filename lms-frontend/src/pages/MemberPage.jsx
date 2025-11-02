import React, { useEffect, useState } from "react";
import API from "../api";

export default function MemberPage() {
  const [members, setMembers] = useState([]);
  const [form, setForm] = useState({
    memberId: "",
    fullName: "",
    email: "",
    phone: "",
    address: "",
    status: "active"
  });

  // Load all members
  const loadData = async () => {
    try {
      const res = await API.get("/members");
      setMembers(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  useEffect(() => { loadData(); }, []);

  // Save or update member
  const saveMember = async (e) => {
    e.preventDefault();
    if (!form.fullName || !form.email) return alert("Full Name and Email required");

    const payload = {
      fullName: form.fullName,
      email: form.email,
      phone: form.phone,
      address: form.address,
      status: form.status
    };

    try {
      if (form.memberId) await API.put(`/members/${form.memberId}`, payload);
      else await API.post("/members", payload);

      setForm({ memberId: "", fullName: "", email: "", phone: "", address: "", status: "active" });
      loadData();
    } catch (err) { console.error(err); }
  };

  // Fill form for editing
  const editMember = (m) => setForm({
    memberId: m.memberId,
    fullName: m.fullName,
    email: m.email,
    phone: m.phone,
    address: m.address,
    status: m.status
  });

  // Delete member
  const deleteMember = async (id) => {
    if (window.confirm("Delete this member?")) {
      await API.delete(`/members/${id}`);
      loadData();
    }
  };

  return (
    <div>
      <h3>Member Form</h3>
      <form onSubmit={saveMember} className="mb-4">
        <input placeholder="Full Name" value={form.fullName} onChange={e => setForm({ ...form, fullName: e.target.value })} className="form-control mb-2" required/>
        <input placeholder="Email" value={form.email} onChange={e => setForm({ ...form, email: e.target.value })} className="form-control mb-2" required/>
        <input placeholder="Phone" value={form.phone} onChange={e => setForm({ ...form, phone: e.target.value })} className="form-control mb-2"/>
        <input placeholder="Address" value={form.address} onChange={e => setForm({ ...form, address: e.target.value })} className="form-control mb-2"/>
        <select value={form.status} onChange={e => setForm({ ...form, status: e.target.value })} className="form-control mb-2">
          <option value="active">Active</option>
          <option value="inactive">Inactive</option>
        </select>
        <button className="btn btn-primary">{form.memberId ? "Update" : "Create"} Member</button>
      </form>

      <h4>All Members</h4>
      <table className="table table-bordered">
        <thead>
          <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Address</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {members.map(m => (
            <tr key={m.memberId}>
              <td>{m.memberId}</td>
              <td>{m.fullName}</td>
              <td>{m.email}</td>
              <td>{m.phone}</td>
              <td>{m.address}</td>
              <td>{m.status}</td>
              <td>
                <button className="btn btn-sm btn-info me-2" onClick={() => editMember(m)}>Edit</button>
                <button className="btn btn-sm btn-danger" onClick={() => deleteMember(m.memberId)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
