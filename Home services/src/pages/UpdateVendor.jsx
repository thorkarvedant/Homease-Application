import { useState, useEffect } from "react";
import axios from "axios";

export default function UpdateVendor() {

  // ✅ read once
  const [loggedUser] = useState(() =>
    JSON.parse(localStorage.getItem("loggedUser"))
  );

  const vendorId = loggedUser?.vendorId;

  const initialFormState = {
    fullName: "",
    email: "",
    phone: "",
    service_price: "",
    serviceType: "",
    area: "",
    shop_address: "",
    password: "123456" // required by backend
  };

  const [form, setForm] = useState(initialFormState);

  // ✅ preload once (no reset on typing)
  useEffect(() => {
    if (loggedUser) {
      setForm({
        fullName: loggedUser.fullName || "",
        email: loggedUser.email || "",
        phone: loggedUser.phone || "",
        service_price: loggedUser.service_price?.toString() || "",
        serviceType: loggedUser.serviceType || "",
        area: loggedUser.area || "",
        shop_address: loggedUser.shop_address || "",
        password: "123456"
      });
    }
  }, []); // 👈 IMPORTANT: empty dependency

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    // ✅ explicit payload (no undefined)
    const payload = {
  fullName: form.fullName.trim(),
  email: form.email.trim(),
  password: form.password || "123456",
  phone: String(form.phone).trim(),   // ✅ FIX
  serviceType: form.serviceType,
  service_price: Number(form.service_price),
  area: form.area,
  shop_address: form.shop_address.trim()
};


    console.log("FINAL PAYLOAD:", payload);

    try {
      const res = await axios.put(
        `http://localhost:8080/api/vendors/${vendorId}`,
        payload,{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
}
      );

      localStorage.setItem("loggedUser", JSON.stringify(res.data));
      alert("Vendor profile updated successfully!");

    } catch (error) {
  console.error(error);

  if (typeof error.response?.data === "string") {
    alert(error.response.data);
  } else if (error.response?.data?.message) {
    alert(error.response.data.message);
  } else {
    alert("Update failed");
  }
}
  };

  return (
    <div className="container my-5" style={{ maxWidth: "500px" }}>
      <h3 className="fw-bold text-center mb-4">Update Vendor Profile</h3>

      <form onSubmit={handleSubmit}>

        <input
          className="form-control mb-3"
          placeholder="Vendor Name"
          name="fullName"
          value={form.fullName}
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

        <input
  className="form-control mb-3"
  placeholder="Phone Number"
  name="phone"
  value={form.phone}
  onChange={(e) => {
    const value = e.target.value.replace(/\D/g, "");
    setForm({ ...form, phone: value });
  }}
  maxLength={10}
  required
/>


        <input
          className="form-control mb-3"
          placeholder="Rate per Hr"
          type="number"
          name="service_price"
          value={form.service_price}
          onChange={handleChange}
          required
        />

        <select
          className="form-select mb-3"
          name="serviceType"
          value={form.serviceType}
          onChange={handleChange}
          required
        >
          <option value="">Select Service</option>
          <option value="ELECTRICIAN">Electrician</option>
          <option value="PLUMBER">Plumber</option>
          <option value="CARPENTER">Carpenter</option>
          <option value="AC_SERVICE">AC Repair</option>
          <option value="SALON">Salon</option>
        </select>

        <select
          className="form-select mb-3"
          name="area"
          value={form.area}
          onChange={handleChange}
          required
        >
          <option value="">Service Area (City)</option>
          <option value="BANER">BANER</option>
          <option value="WAKAD">WAKAD</option>
          <option value="AUNDH">AUNDH</option>
          <option value="CHICHWAD">CHICHWAD</option>
          <option value="UNDRI">UNDRI</option>
        </select>

        <input
          className="form-control mb-3"
          placeholder="shop Address"
          name="shop_address"
          value={form.shop_address}
          onChange={handleChange}
          required
        />

        <input
          className="form-control mb-4"
          placeholder="Password"
          type="password"
          name="password"
          value={form.password}
          onChange={handleChange}
          required
        />

        <button className="btn btn-warning w-100 fw-semibold">
          Update
        </button>

      </form>
    </div>
  );
}
