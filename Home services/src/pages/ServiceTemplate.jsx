import { FaStar } from "react-icons/fa";
import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { createBooking } from "../services/bookingService";
import { getVendorsByServiceType } from "../services/vendorService";

export default function ServiceTemplate({ upcomingServices, setUpcomingServices }) {
  const { serviceType } = useParams();
  const [vendors, setVendors] = useState([]);
  const [showPopup, setShowPopup] = useState(false);

  useEffect(() => {
  getVendorsByServiceType(serviceType.toUpperCase())
    .then(res => {
      console.log("VENDORS FROM API:", res.data);
      setVendors(res.data);
    })
    .catch(err => {
      console.error("VENDOR API ERROR:", err.response?.status, err.response?.data);
    });
}, [serviceType]);

  const handleBookNow = async (vendor) => {
  try {
    const customer = JSON.parse(localStorage.getItem("loggedUser"));

    const payload = {
      customerId: customer.id,        // CUSTOMER table ID
      vendorId: vendor.vendorId       // VENDOR table ID
    };

    console.log("BOOKING PAYLOAD:", payload);

    await createBooking(payload);

    setVendors(prev =>
      prev.map(v =>
        v.vendorId === vendor.vendorId
          ? { ...v, isAvailable: true } //its should be false , because already we added below 
          // , we can click button only when the vendor is available , so after 
          // click on the booking vendor it should be unavailable so availability should be false. 
          : v
      )
    );

    setShowPopup(true);  //popup will be dislayed
    setTimeout(() => setShowPopup(false), 3000); //popup will be hide

  } catch (err) {
    console.error("BOOKING ERROR:", err.response?.data || err);
    alert("Booking failed");
  }
};


  return (
    <div className="container my-4">
      <h4 className="fw-bold mb-4">{serviceType.toUpperCase()}</h4>

      <table className="table table-bordered align-middle">
        <thead className="table-light">
          <tr>
            <th>Name</th>
            <th>Rating</th>
            <th>Vedor Availability</th>
            <th>Book Now</th>
          </tr>
        </thead>

        <tbody>
          {vendors.map(vendor => (
            <tr key={vendor.vendorId}>
              <td>{vendor.fullName}</td>

              <td className="text-warning">
  {Array.from({ length: 5 }).map((_, i) => (
    <FaStar
      key={i}
      color={i < Math.round(vendor.ratingAvg || 0) ? "#ffc107" : "#e4e5e9"}
    />
  ))}
  <span className="ms-2">
    ({vendor.ratingAvg?.toFixed(1) || "0.0"}) ({vendor.ratingCount || 0})
  </span>
</td>
              <td>
                {vendor.isAvailable ? (
                  <span className="badge bg-success">Available</span>
                ) : (
                  <span className="badge bg-secondary">Busy</span>
                )}
              </td>

              <td>
                <button
                  className="btn btn-warning btn-sm"
                  disabled={!vendor.isAvailable}
                  onClick={() => handleBookNow(vendor)}
                >
                  BOOK NOW
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {showPopup && (
        <div className="alert alert-success text-center mt-3">
          Booking created successfully
        </div>
      )}
    </div>
  );
}
