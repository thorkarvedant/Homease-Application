import { Link, useNavigate } from "react-router-dom";
import { useEffect, useState } from "react";

export default function Navbar() {
  const navigate = useNavigate();
  const [user, setUser] = useState(null);

  // Load user on refresh
  useEffect(() => {
    const storedUser = localStorage.getItem("loggedUser");
    if (storedUser) {
      setUser(JSON.parse(storedUser));
    }
  }, []);

  // Listen to login/logout changes
  useEffect(() => {
    const handleAuthChange = () => {
      const storedUser = localStorage.getItem("loggedUser");
      setUser(storedUser ? JSON.parse(storedUser) : null);
    };

    window.addEventListener("authChange", handleAuthChange);
    return () => window.removeEventListener("authChange", handleAuthChange);
  }, []);

  const handleLogout = () => {
    localStorage.removeItem("loggedUser");
    setUser(null);
    window.dispatchEvent(new Event("authChange"));
    navigate("/");
  };

  return (
    <nav className="navbar navbar-expand-lg bg-white shadow-sm px-4">
      {/* BRAND */}
      <span className="navbar-brand fw-bold fs-3">Home Care</span>

      {/* AUTH SECTION */}
      <div className="ms-3">
        {!user ? (
          <button
            className="btn btn-warning"
            data-bs-toggle="modal"
            data-bs-target="#loginModal"
          >
            LOGIN
          </button>
        ) : (
          <div className="d-flex align-items-center gap-3">
            <span className="fw-semibold text-dark">
              Welcome, {user.fullName}
            </span>
            <button
              className="btn btn-outline-danger btn-sm"
              onClick={handleLogout}
            >
              LOGOUT
            </button>
          </div>
        )}
      </div>

      {/* NAV LINKS */}
      <ul className="navbar-nav ms-auto gap-4 fw-semibold">
        <li className="nav-item">
          <Link to="/" className="text-decoration-none text-dark">
            HOME
          </Link>
        </li>

        <li className="nav-item">
          <Link to="/about" className="text-decoration-none text-dark">
            ABOUT US
          </Link>
        </li>
      </ul>
    </nav>
  );
}
