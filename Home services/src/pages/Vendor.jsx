import { useEffect, useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

export default function Vendor() {
  const navigate = useNavigate();
  const vendor = JSON.parse(localStorage.getItem("loggedUser"));

  const [requests, setRequests] = useState([]);

  useEffect(() => {
    loadRequests();
  }, []);

  const loadRequests = async () => {
    try {
      const res = await axios.get(
        `http://localhost:8080/api/bookings/vendor/${vendor.vendorId}`,{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
}
      );

      setRequests(
        res.data.map(b => ({
          id: b.id,
          name: b.customerName,
          phone: b.customer_phone,
          address: b.customer_address,
          area: b.customer_area,
          status: b.request_status,
        }))
      );
    } catch (err) {
      console.error("Failed to load bookings", err);
    }
  };

  /* UPDATE STATUS */
  const updateStatus = async (id, newStatus) => {
    try {
      await axios.patch(
        `http://localhost:8080/api/bookings/${id}/status`,
        null,
        { params: { status: newStatus },headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  } }
      );
      loadRequests();
    } catch (err) {
      alert("Status update failed");
    }
  };

  /* GENERATE BILL */
  const generateBill = async (req) => {
    try {
      await axios.post("http://localhost:8080/api/invoices", {
        bookingId: req.id
      },{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
});
      alert("Invoice generated successfully");
    } catch (err) {
      alert("Invoice already generated or failed");
    }
  };

  /* ❌ DELETE VENDOR ACCOUNT */
  const deleteAccount = async () => {
  if (!window.confirm("Are you sure you want to delete your account?")) return;

  try {
    await axios.delete(
      `http://localhost:8080/api/vendors/${vendor.vendorId}`,{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
}
    );

    // ✅ AUTO LOGOUT
    localStorage.clear();

    // ✅ REDIRECT TO HOME PAGE
    navigate("/", { replace: true });
    window.location.reload(); // force Home render

  } catch (err) {
    console.error(err);
    alert("Failed to delete account");
  }
};



  return (
    <div className="container my-5">
      <h2 className="fw-bold mb-4">Vendor Dashboard</h2>

      <h4 className="fw-bold mb-3">Customer Service Requests</h4>

      <table className="table table-bordered align-middle">
        <thead className="table-light">
          <tr>
            <th>Customer Name</th>
            <th>Phone</th>
            <th>Address</th>
            <th>Area</th>
            <th>Status</th>
            <th>Action</th>
            <th>Generate Bill</th>
          </tr>
        </thead>

        <tbody>
          {requests.map((req) => (
            <tr key={req.id}>
              <td>{req.name}</td>
              <td>{req.phone}</td>
              <td>{req.address}</td>
              <td>{req.area}</td>

              <td>
                <span
                  className={`badge ${
                    req.status === "ACCEPTED"
                      ? "bg-success"
                      : req.status === "REJECTED"
                      ? "bg-danger"
                      : req.status === "COMPLETED"
                      ? "bg-primary"
                      : "bg-warning text-dark"
                  }`}
                >
                  {req.status}
                </span>
              </td>

              <td>
                <button
                  className="btn btn-success btn-sm me-2"
                  disabled={req.status !== "PENDING"}
                  onClick={() => updateStatus(req.id, "ACCEPTED")}
                >
                  Accept
                </button>

                <button
                  className="btn btn-danger btn-sm me-2"
                  disabled={req.status !== "PENDING"}
                  onClick={() => updateStatus(req.id, "REJECTED")}
                >
                  Reject
                </button>

                <button
                  className="btn btn-primary btn-sm"
                  disabled={req.status !== "ACCEPTED"}
                  onClick={() => updateStatus(req.id, "COMPLETED")}
                >
                  Completed
                </button>
              </td>

              <td>
                <button
                  className="btn btn-warning btn-sm fw-semibold"
                  disabled={req.status !== "COMPLETED"}
                  onClick={() => generateBill(req)}
                >
                  Generate Bill
                </button>
              </td>
            </tr>
          ))}

          {requests.length === 0 && (
            <tr>
              <td colSpan="7" className="text-center text-muted">
                No service requests
              </td>
            </tr>
          )}
        </tbody>
      </table>

      {/* UPDATE LINK */}
      <br />
      <p
        className="text-center text-primary"
        style={{ cursor: "pointer" }}
        onClick={() => navigate("/update-vendor")}
      >
        Update Your Account info
      </p>

      {/* DELETE ACCOUNT */}
      <p
        className="text-center text-danger fw-bold"
        style={{ cursor: "pointer" }}
        onClick={deleteAccount}
      >
        Delete My Account
      </p>
    </div>
  );
}
