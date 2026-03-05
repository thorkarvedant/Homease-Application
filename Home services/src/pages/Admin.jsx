import { useState, useEffect } from "react";
import axios from "axios";

export default function Admin() {

  const [customers, setCustomers] = useState([]);
  const [vendors, setVendors] = useState([]);

  useEffect(() => {
    loadUsers();
  }, []);

  const loadUsers = async () => {
    try {
      const res = await axios.get("http://localhost:8080/api/users",{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
});
      const allUsers = res.data || [];

      setCustomers(allUsers.filter(u => u.role === "CUSTOMER"));
      setVendors(allUsers.filter(u => u.role === "VENDOR"));

    } catch (err) {
      console.error("Failed to load users", err);
    }
  };

  // ✅ FIXED DELETE FUNCTION (endpoint + params)
  const deleteUser = async (userId, role) => {
    if (!window.confirm("Are you sure?")) return;

    try {
      await axios.delete("http://localhost:8080/api/users/delete", {
        params: {
          userId: userId,
          role: role
        },
        headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
      });

      loadUsers();

    } catch (err) {
      console.error(err);
      alert("Delete failed");
    }
  };

  return (
    <div className="container my-5">
      <h2 className="fw-bold mb-4">Admin Dashboard</h2>

      {/* STATS */}
      <div className="row mb-5">
        <div className="col-md-6">
          <div className="card text-center shadow-sm">
            <div className="card-body">
              <h5>Total Customers</h5>
              <h2 className="text-primary">{customers.length}</h2>
            </div>
          </div>
        </div>

        <div className="col-md-6">
          <div className="card text-center shadow-sm">
            <div className="card-body">
              <h5>Total Vendors</h5>
              <h2 className="text-success">{vendors.length}</h2>
            </div>
          </div>
        </div>
      </div>

      {/* CUSTOMERS */}
      <h4 className="fw-bold mb-3">Registered Customers</h4>
      <table className="table table-bordered">
        <thead>
          <tr>
            <th>Name</th>
            <th>Email</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          {customers.map(c => ( //always we have to access with the help of key , otherwise it will throw error 
            <tr key={c.id}> 
              <td>{c.fullName}</td>
              <td>{c.email}</td>
              <td>
                <button
                  className="btn btn-danger btn-sm"
                  onClick={() => deleteUser(c.id, c.role)}
                >
                  Remove
                </button>
              </td>
            </tr>
          ))}
          {customers.length === 0 && (
            <tr>
              <td colSpan="3" className="text-center text-muted">
                No customers
              </td>
            </tr>
          )}
        </tbody>
      </table>

      {/* VENDORS */}
      <h4 className="fw-bold mb-3 mt-5">Registered Vendors</h4>
      <table className="table table-bordered">
        <thead>
          <tr>
            <th>Name</th>
            <th>Role</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          {vendors.map(v => (
            <tr key={v.id}>
              <td>{v.fullName}</td>
              <td>{v.role}</td>
              <td>
                <button
                  className="btn btn-danger btn-sm"
                  onClick={() => deleteUser(v.id, v.role)}
                >
                  Remove
                </button>
              </td>
            </tr>
          ))}
          {vendors.length === 0 && (
            <tr>
              <td colSpan="3" className="text-center text-muted">
                No vendors
              </td>
            </tr>
          )}
        </tbody>
      </table>
    </div>
  );
}
