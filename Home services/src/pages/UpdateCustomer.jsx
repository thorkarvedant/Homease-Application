import { useState, useEffect } from "react";
import axios from "axios";

export default function UpdateCustomer() {

  // 🔑 logged-in customer (saved after login)
  const loggedUser = JSON.parse(localStorage.getItem("loggedUser"));
  const customerId = loggedUser?.userId; // backend expects userId

  const initialFormState = {
    fullName: "",
    phone: "",
    address: "",
    area: "",
    password: ""
  };

  const [form, setForm] = useState(initialFormState);

  // 🔄 preload existing data
  useEffect(() => {
  const storedUser = JSON.parse(localStorage.getItem("loggedUser"));

  if (!storedUser) return;

  console.log("AREA FROM STORAGE =", storedUser?.area)
  setForm({    
    fullName: storedUser.fullName || "",
    email: storedUser.email || "",
    phone: storedUser.phone || "",
    address: storedUser.address || "",
    area: storedUser.area ? storedUser.area.toUpperCase() : "", // ✅ SAFE
    password: ""
  });

  console.log("AREA FROM STORAGE:", storedUser.area);
}, []);


  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      // ✅ UPDATE API
      const res = await axios.put(
        `http://localhost:8080/api/customers/${customerId}`,
        form,{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
}
      );

      // 🔄 update localStorage
      localStorage.setItem("loggedUser", JSON.stringify(res.data));

      alert("Profile updated successfully!");

    } catch (error) {
      console.error(error);
      alert(error.response?.data || "Update failed");
    }
  };

  return (
    <div className="container my-5" style={{ maxWidth: "500px" }}>
      <h3 className="fw-bold text-center mb-4">Update Profile</h3>

      <form onSubmit={handleSubmit}>

        <input
          className="form-control mb-3"
          placeholder="Full Name"
          name="fullName"
          value={form.fullName}
          onChange={handleChange}
          required
        />

        <input
          className="form-control mb-3"
          placeholder="Phone Number"
          name="phone"
          value={form.phone}
          onChange={handleChange}
          required
        />

        <input
          className="form-control mb-3"
          placeholder="Address"
          name="address"
          value={form.address}
          onChange={handleChange}
          required
        />

        <input
          className="form-control mb-3"
          placeholder="Email"
          type="email"
          name="email"
          value={form.email}
          onChange={handleChange}
          required
        />

        <select
          className="form-select mb-3"
          name="area"
          value={form.area}
          onChange={handleChange}
          required
        >
          <option value="">Service Area (City)</option>
          <option value="CHICHWAD">CHICHWAD</option>
          <option value="WAKAD">WAKAD</option>
          <option value="BANER">BANER</option>
          <option value="AUNDH">AUNDH</option>
          <option value="UNDRI">UNDRI</option>
        </select>

        <input
          className="form-control mb-4"
          placeholder="New Password (optional)"
          name="password"
          type="password"
          value={form.password}
          onChange={handleChange}
        />

        <button className="btn btn-warning w-100 fw-semibold">
          Update
        </button>

      </form>
    </div>
  );
}
