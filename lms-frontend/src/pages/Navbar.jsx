import React from "react";
import { FaBook } from "react-icons/fa";
import "./Navbar.css";

export default function Navbar(){
  return (
    <header className="navbar">
      <div className="nav-inner container">
        <div style={{display:"flex", alignItems:"center", gap:12}}>
          <FaBook size={28} color="#fff"/>
          <h1 style={{color:"#fff", margin:0}}>Valentine Library Management S</h1>
        </div>
        <div className="small" style={{color:"#fff"}}>A simple library management frontend</div>
      </div>
    </header>
  );
}
