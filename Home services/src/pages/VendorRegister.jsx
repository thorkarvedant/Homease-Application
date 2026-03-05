import { useState } from "react";
import axios from "axios";

export default function VendorRegister() {
  const initialFormState = {
    fullName: "",
    email: "",
    phone: "",
    service_price: "",
    serviceType: "",
    area: "",
    shop_address: "",
    password: ""
  };

  const [form, setForm] = useState(initialFormState);
  const [errors, setErrors] = useState({});

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value
    });

    // clear error for that field
    setErrors({
      ...errors,
      [e.target.name]: ""
    });
  };

  const validate = () => {
    const newErrors = {};

   if (!form.fullName.trim()) {
  newErrors.fullName = "Vendor name is required";
} else if (!/^[A-Za-z ]+$/.test(form.fullName)) {
  newErrors.fullName = "Vendor name can contain only letters";
}

    if (!form.email)
      newErrors.email = "Email is required";
    else if (!/\S+@\S+\.\S+/.test(form.email))
      newErrors.email = "Enter a valid email address";

    if (!form.phone)
      newErrors.phone = "Phone number is required";
    else if (!/^[0-9]{10}$/.test(form.phone))
      newErrors.phone = "Phone number must be 10 digits";

    if (!form.service_price)
      newErrors.service_price = "Rate per hour is required";
    else if (form.service_price < 0)
      newErrors.service_price = "Rate must be greater than 0";

    if (!form.serviceType)
      newErrors.serviceType = "Please select a service";

    if (!form.area)
      newErrors.area = "Please select service area";

    if (!form.shop_address.trim())
      newErrors.shop_address = "Shop address is required";

    if (!form.password) {
  newErrors.password = "Password is required";
} else if (form.password.length < 6) {
  newErrors.password = "Password must be at least 6 characters";
} else if (!/^(?=.*[A-Za-z])(?=.*\d)(?=.*[@$!%*#?&])[A-Za-z\d@$!%*#?&]+$/.test(form.password)) {
  newErrors.password =
    "Password must contain letters, one number, and one special character";
}

    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!validate()) return;

    console.log("Sending customer register data:", form);
    try {
      await axios.post("http://localhost:8080/api/vendors/register", form);
      alert("Vendor registered successfully!");
      setForm(initialFormState);
      setErrors({});
    } catch (error) {
      console.error(error);
      alert("Vendor registration failed");
    }
  };

  return (
    <div className="container my-5" style={{ maxWidth: "500px" }}>
      <h3 className="fw-bold text-center mb-4">Vendor Registration</h3>

      <form onSubmit={handleSubmit}>
        <input
          className="form-control mb-1"
          placeholder="Vendor Name"
          name="fullName"
          value={form.fullName}
          onChange={handleChange}
        />
        {errors.fullName && <small className="text-danger">{errors.fullName}</small>}

        <input
          className="form-control mb-1 mt-3"
          placeholder="Email"
          type="email"
          name="email"
          value={form.email}
          onChange={handleChange}
        />
        {errors.email && <small className="text-danger">{errors.email}</small>}

        <input
          className="form-control mb-1 mt-3"
          placeholder="Phone Number"
          name="phone"
          value={form.phone}
          onChange={handleChange}
        />
        {errors.phone && <small className="text-danger">{errors.phone}</small>}

        <input
          className="form-control mb-1 mt-3"
          placeholder="Rate per Hr"
          type="number"
          name="service_price"
          value={form.service_price}
          onChange={handleChange}
        />
        {errors.service_price && (
          <small className="text-danger">{errors.service_price}</small>
        )}

        <select
          className="form-select mb-1 mt-3"
          name="serviceType"
          value={form.serviceType}
          onChange={handleChange}
        >
          <option value="">Select Service</option>
          <option value="ELECTRICIAN">Electrician</option>
          <option value="PLUMBER">Plumber</option>
          <option value="CARPENTER">Carpenter</option>
          <option value="AC_SERVICE">AC Repair</option>
          <option value="SALON">Salon</option>
        </select>
        {errors.serviceType && (
          <small className="text-danger">{errors.serviceType}</small>
        )}

        <select
          className="form-select mb-1 mt-3"
          name="area"
          value={form.area}
          onChange={handleChange}
        >
          <option value="">Service Area (City)</option>
          <option value="BANER">BANER</option>
          <option value="WAKAD">WAKAD</option>
          <option value="AUNDH">AUNDH</option>
          <option value="CHICHWAD">CHICHWAD</option>
          <option value="UNDRI">UNDRI</option>
        </select>
        {errors.area && <small className="text-danger">{errors.area}</small>}

        <input
          className="form-control mb-1 mt-3"
          placeholder="Shop Address"
          name="shop_address"
          value={form.shop_address}
          onChange={handleChange}
        />
        {errors.shop_address && (
          <small className="text-danger">{errors.shop_address}</small>
        )}

        <input
          className="form-control mb-1 mt-3"
          placeholder="Password"
          type="password"
          name="password"
          value={form.password}
          onChange={handleChange}
        />
        {errors.password && (
          <small className="text-danger">{errors.password}</small>
        )}

        <button className="btn btn-warning w-100 fw-semibold mt-4">
          Register
        </button>
      </form>
    </div>
  );
}
