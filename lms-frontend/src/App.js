import React, { useState } from "react";
import { BrowserRouter as Router, Routes, Route, Link } from "react-router-dom";
import { FaBars, FaUser, FaBook, FaClipboardList, FaMoneyBill} from "react-icons/fa";
import LibrarianPage from "./pages/LibrarianPage";
import MemberPage from "./pages/MemberPage";
import BookPage from "./pages/BookPage";
import BorrowPage from "./pages/BorrowPage";
import FinePage from "./pages/FinePage";

import "./App.css";

function App() {
  const [sidebarOpen, setSidebarOpen] = useState(true);

  return (
    <Router>
      <div className="dashboard">
        <aside className={sidebarOpen ? "sidebar open" : "sidebar collapsed"}>
          <div className="sidebar-header">
            <h2 className="logo">{sidebarOpen ? "Valentine LMS" : "V"}</h2>
            <FaBars className="toggle-btn" onClick={() => setSidebarOpen(!sidebarOpen)} />
          </div>
          <nav className="nav-links">
            <Link to="/librarians" title="Librarians"><FaUser /> {sidebarOpen && "Librarians"}</Link>
            <Link to="/members" title="Members"><FaUser /> {sidebarOpen && "Members"}</Link>
            <Link to="/books" title="Books"><FaBook /> {sidebarOpen && "Books"}</Link>
            <Link to="/borrows" title="Borrows"><FaClipboardList /> {sidebarOpen && "Borrows"}</Link>
            <Link to="/fines" title="Fines"><FaMoneyBill /> {sidebarOpen && "Fines"}</Link>
          </nav>
        </aside>

        <main className="main-content">
          <Routes>
            <Route path="/" element={<h2>Welcome to Valentine Library Management System</h2>} />
            <Route path="/librarians" element={<LibrarianPage />} />
            <Route path="/members" element={<MemberPage />} />
            <Route path="/books" element={<BookPage />} />
            <Route path="/borrows" element={<BorrowPage />} />
            <Route path="/fines" element={<FinePage />} />
          </Routes>
        </main>
      </div>
    </Router>
  );
}

export default App;
