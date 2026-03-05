import { useEffect, useState } from "react";
import axios from "axios";
import { FaStar } from "react-icons/fa";

export default function UpcomingServices() {
  const user = JSON.parse(localStorage.getItem("loggedUser"));

  const [services, setServices] = useState([]);
  const [showBill, setShowBill] = useState(false);
  const [bill, setBill] = useState(null);

  /* LOAD ALL CUSTOMER BOOKINGS */
  useEffect(() => {
    loadBookings();
  }, []);

  const loadBookings = async () => {
    try {
      const res = await axios.get(
        `http://localhost:8080/api/bookings/customer/by-user/${user.userId}`,{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
}
      );

      setServices(
        res.data.map(b => ({
          id: b.id,
          service: b.serviceType,
          vendor: b.vendor_name,
          phone: b.vendor_phone,
          status: b.request_status,
          rating: b.rating ?? 0,   // ⭐ existing rating if present
          rated: b.rating != null, // ⭐ lock if already rated
          totalAmount: b.totalAmount
        }))
      );
    } catch (err) {
      console.error("Failed to load bookings", err);
    }
  };

  /* ⭐ SAVE RATING (BACKEND) */
  const handleRating = async (bookingId, value) => {
    try {
     await axios.post(
  `http://localhost:8080/api/bookings/${bookingId}/rating`,
  null,
  {
    params: { rating: value },
    headers: {
      Authorization: `Bearer ${localStorage.getItem("token")}`
    }
  }
);

      // ✅ lock rating in UI
      setServices(prev =>
        prev.map(s =>
          s.id === bookingId
            ? { ...s, rating: value, rated: true }
            : s
        )
      );
    } catch (err) {
      alert("Rating already submitted");
    }
  };

  /* VIEW BILL */
  const openBill = async (booking) => {
    try {
      const res = await axios.get(
        `http://localhost:8080/api/invoices/booking/${booking.id}`,{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
}
      );
      setBill(res.data);
      setShowBill(true);
    } catch (err) {
      alert("Invoice not generated yet");
    }
  };

  const closeBill = () => {
    setShowBill(false);
    setBill(null);
  };

  /* 💳 PAY NOW (DUMMY RAZORPAY) */
  const payNow = async () => {
  if (!window.Razorpay) {
    alert("Razorpay SDK not loaded");
    return;
  }

  if (bill.status === "PAID") return;

  const options = {
    key: "rzp_test_1DP5mmOlF5G5ag",
    amount: Math.round(Number(bill.amount) * 100), // paisa
    currency: "INR",
    name: "Homi Care",
    description: "Service Payment",
    handler: async function (response) {
      // ✅ SUCCESS
      alert("Payment Successful");

      await axios.patch(
  `http://localhost:8080/api/invoices/${bill.id}/status`,
  null,
  {
    params: { status: "PAID" },
    headers: {
      Authorization: `Bearer ${localStorage.getItem("token")}`
    }
  }
);

      setBill(prev => ({ ...prev, status: "PAID" }));
    },
    modal: {
      ondismiss: function () {
        alert("Payment cancelled");
      }
    },
    prefill: {
      name: bill.customerName,
    },
    theme: {
      color: "#3399cc",
    },
  };

  const rzp = new window.Razorpay(options);
  rzp.open();
};




const statusColor = (status) => {
  switch (status) {
    case "COMPLETED":
      return "bg-success";
    case "ACCEPTED":
      return "bg-primary";
    case "REJECTED":
      return "bg-danger";
    default:
      return "bg-secondary";
  }
}

  useEffect(() => {
  console.log(bill);
}, [bill]);


  return (
    <div className="container my-5">
      <h3 className="fw-bold mb-4">Upcoming Services</h3>

      <table className="table table-bordered align-middle">
        <thead className="table-light">
          <tr>
            <th>Service</th>
            <th>Service Provider</th>
            <th>Mobile Number</th>
            <th>Request Status</th>
            <th>Rating</th>
            <th>Bill</th>
          </tr>
        </thead>

        <tbody>
          {services.length === 0 && (
            <tr>
              <td colSpan="6" className="text-center text-muted">
                No bookings found
              </td>
            </tr>
          )}

          {services.map(item => (
            <tr key={item.id}>
              <td>{item.service}</td>
              <td>{item.vendor}</td>
              <td>{item.phone}</td>
              <td>
                <span className={`badge ${statusColor(item.status)}`}>
                  {item.status}
                </span>
              </td>

              {/* ⭐ RATING */}
              <td>
                {[1, 2, 3, 4, 5].map(star => (
                  <FaStar
                    key={star}
                    size={18}
                    style={{
                      cursor:
                        item.status === "COMPLETED" && !item.rated
                          ? "pointer"
                          : "not-allowed"
                    }}
                    color={
                      star <= item.rating
                        ? "#ffc107"
                        : "#e4e5e9"
                    }
                    onClick={() =>
                      item.status === "COMPLETED" &&
                      !item.rated &&
                      handleRating(item.id, star)
                    }
                  />
                ))}
              </td>

              {/* BILL */}
              <td>
                <button
                  className="btn btn-warning btn-sm"
                  disabled={item.status !== "COMPLETED"}
                  onClick={() => openBill(item)}
                >
                  View Bill
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {/* ================= BILL MODAL ================= */}
      {showBill && bill && (
        <div
          className="modal fade show d-block"
          style={{ backgroundColor: "rgba(0,0,0,0.5)" }}
        >
          <div className="modal-dialog modal-lg modal-dialog-centered">
            <div className="modal-content p-4">

              <h4 className="fw-bold mb-3">Service Invoice</h4>
              
              <div className="mb-2">
                <strong>Customer:</strong> {bill.customerName}
              </div>
              <div className="mb-2">
                <strong>Service Provider:</strong> {bill.vendorName}
              </div>
              <div className="mb-3">
                <strong>Service:</strong> {bill.serviceType}
              </div>
              <div className="mb-3">
                <strong>Payment Status:</strong> {bill.status}
              </div>

              <table className="table table-bordered">
                <thead className="table-light">
                  <tr>
                    <th>Service Rate / Hour</th>
                    <th>No. of Hours</th>
                    <th>Total Amount</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td>₹ {bill.ratePerHour}</td>
                    <td>{bill.hours}</td>
                    <td className="fw-bold">₹ {bill.amount}</td>
                  </tr>
                </tbody>
              </table>

              <div className="d-flex justify-content-end mt-3">
                <button
                  className="btn btn-secondary me-2"
                  onClick={closeBill}
                >
                  Close
                </button>
                <button
  className="btn btn-success"
  onClick={payNow}
  disabled={bill.status === "PAID"}
>
  {bill.status === "PAID" ? "Paid" : "Pay Now"}
</button>

              </div>

            </div>
          </div>
        </div>
      )}
    </div>
  );
}
