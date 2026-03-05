import { useState } from "react";
import { useNavigate } from "react-router-dom";
import axios from "axios";

export default function LoginModal() {
  const [role, setRole] = useState(null);
  const [form, setForm] = useState({
    email: "",
    password: ""
  });

  const navigate = useNavigate();

  const handleChange = (e) => {
    setForm({ //updated value is setted in the form 
      ...form, //copy of old form values will be copied 
      [e.target.name]: e.target.value //new value is added 
    });
  };

  const handleLogin = async () => {
    try {
      let url = "";

      if (role === "/customer") {
        url = "http://localhost:8080/api/customers/login";
      } else if (role === "/vendor") {
        url = "http://localhost:8080/api/vendors/login";
      } else if (role === "/admin") {
        url = "http://localhost:8080/api/admin/login";
      } else {
        alert("Please select a role");
        return;
      }

      const payload = {
        email: form.email.trim(),
        password: form.password
      };

      const res = await axios.post(url, payload, {
  headers: {//here we havent logged in thats why we havent use Authourization token here in header
    "Content-Type": "application/json",
    "Accept": "application/json",   // ✅ ADD THIS
  }
});
console.error("Token in login response:", res.data.token);
// 🚨 SAFETY CHECK
      if (!res.data || !res.data.token) {
        console.error("Token missing in login response:", res.data);
        alert("Login failed: token not received");
        return;
      }

// ✅ SAVE USER DATA as a object
const userData = {
  ...res.data,
  area: res.data.area ? res.data.area.toUpperCase() : ""
};

localStorage.setItem("token", res.data.token);  //this saves token in localStorage

      localStorage.setItem("loggedUser", JSON.stringify(userData));

      // notify Navbar
      window.dispatchEvent(new Event("authChange"));

      // close modal
      const modalEl = document.getElementById("loginModal");
      const modalInstance = window.bootstrap?.Modal.getInstance(modalEl);
      modalInstance?.hide();

      // reset form
      setForm({ email: "", password: "" });

      // navigate to role dashboard
      navigate(role);

    } catch (error) {
      console.error("Login error:", error);
      alert("Login access denied");
    }
  };

  return (
    <div className="modal fade" id="loginModal" tabIndex="-1">
      <div className="modal-dialog modal-dialog-centered">
        <div className="modal-content p-4">

          {/* ROLE SELECTION */}
          {!role && (
            <>
              <h5 className="text-center mb-4">Select Role</h5>
              <div className="d-flex justify-content-between">
                <button
                  className="btn btn-outline-primary"
                  onClick={() => setRole("/admin")}
                >
                  Admin
                </button>
                <button
                  className="btn btn-outline-primary"
                  onClick={() => setRole("/customer")}
                >
                  Customer
                </button>
                <button
                  className="btn btn-outline-primary"
                  onClick={() => setRole("/vendor")}
                >
                  Vendor
                </button>
              </div>
            </>
          )}

          {/* LOGIN FORM */}
          {role && (
            <>
              <h5 className="text-center mb-3">
                {role.replace("/", "").toUpperCase()} Login
              </h5>

              <input
                type="email"
                className="form-control mb-3"
                placeholder="Email e.g abc@gmail.com"
                name="email"
                value={form.email}
                onChange={handleChange}
                required
              />

              <input
                type="password"
                className="form-control mb-3"
                placeholder="Password e.g abc@1234"
                name="password"
                value={form.password}
                onChange={handleChange}
                required
              />

              <button
                type="button"
                className="btn btn-warning w-100 mb-3"
                onClick={handleLogin}
              >
                Login
              </button>

              {/* REGISTER LINK */}
              <p
                className="text-center text-primary"
                style={{ cursor: "pointer" }}
                onClick={() =>
                  navigate(
                    role === "/customer"
                      ? "/CustomerRegister"
                      : "/VendorRegister"
                  )
                }
              >
                Register if no account
              </p>

              {/* BACK */}
              <button
                className="btn btn-link text-decoration-none"
                onClick={() => setRole(null)}
              >
                ← Select role if role is not yours
              </button>
            </>
          )}

        </div>
      </div>
    </div>
  );
}
