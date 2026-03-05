import { useState } from "react";
import axios from "axios";

export default function CustomerRegister() {
  const initialFormState = {
    fullName: "",
    email: "",
    phone: "",
    address: "",
    area: "",
    password: ""
  };

  const [form, setForm] = useState(initialFormState);
  const [errors, setErrors] = useState({});

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value
    });

    setErrors({
      ...errors,
      [e.target.name]: ""
    });
  };

  const validate = () => {
    const newErrors = {};

    if (!form.fullName.trim()) {
      newErrors.fullName = "Full name is required";
    } else if (!/^[A-Za-z ]+$/.test(form.fullName)) {
      newErrors.fullName = "Name can contain only letters";
    }

    if (!form.email) {
      newErrors.email = "Email is required";
    } else if (!/\S+@\S+\.\S+/.test(form.email)) {
      newErrors.email = "Enter a valid email address";
    }

    if (!form.phone) {
      newErrors.phone = "Phone number is required";
    } else if (!/^[0-9]{10}$/.test(form.phone)) {
      newErrors.phone = "Phone number must be 10 digits";
    }

    if (!form.address.trim()) {
      newErrors.address = "Address is required";
    }

    if (!form.area) {
      newErrors.area = "Please select service area";
    }

    if (!form.password) {
      newErrors.password = "Password is required";
    } else if (form.password.length < 6) {
      newErrors.password = "Password must be at least 6 characters";
    } else if (
      !/^(?=.*[A-Za-z])(?=.*\d)(?=.*[@$!%*#?&])[A-Za-z\d@$!%*#?&]+$/.test(
        form.password
      )
    ) {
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
      await axios.post("http://localhost:8080/api/customers/register", form);
      alert("Customer registered successfully!");
      setForm(initialFormState);
      setErrors({});
    } catch (error) {
      console.error(error);
      alert("Registration failed");
    }
  };

  return (
    <div className="container my-5" style={{ maxWidth: "500px" }}>
      <h3 className="fw-bold text-center mb-4">Customer Registration</h3>

      <form onSubmit={handleSubmit}>
        <input
          className="form-control mb-1"
          placeholder="Full Name"
          name="fullName"
          value={form.fullName}
          onChange={handleChange}
        />
        {errors.fullName && <small className="text-danger">{errors.fullName}</small>}

        <input
          className="form-control mb-1 mt-3"
          placeholder="Email"
          name="email"
          type="email"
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
          placeholder="Address"
          name="address"
          value={form.address}
          onChange={handleChange}
        />
        {errors.address && <small className="text-danger">{errors.address}</small>}

        <select
          className="form-select mb-1 mt-3"
          name="area"
          value={form.area}
          onChange={handleChange}
        >
          <option value="">Service Area (City)</option>
          <option value="CHICHWAD">CHICHWAD</option>
          <option value="WAKAD">WAKAD</option>
          <option value="BANER">BANER</option>
          <option value="AUNDH">AUNDH</option>
          <option value="UNDRI">UNDRI</option>
        </select>
        {errors.area && <small className="text-danger">{errors.area}</small>}

        <input
          className="form-control mb-1 mt-3"
          placeholder="Password"
          name="password"
          type="password"
          value={form.password}
          onChange={handleChange}
        />
        {errors.password && <small className="text-danger">{errors.password}</small>}

        <button className="btn btn-warning w-100 fw-semibold mt-4">
          Register
        </button>
      </form>
    </div>
  );
}
