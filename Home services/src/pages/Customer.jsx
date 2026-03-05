import { useNavigate } from "react-router-dom";
import axios from "axios";
import MostUsedServices from "../components/MostUsedServices";
import ServiceIcons from "../components/ServiceIcons";

export default function Customer() {
  const navigate = useNavigate();
  const customer = JSON.parse(localStorage.getItem("loggedUser"));

  /* ❌ DELETE CUSTOMER ACCOUNT */
  const deleteAccount = async () => {
    if (!window.confirm("Are you sure you want to delete your account?")) return;

    try {
      await axios.delete(
        `http://localhost:8080/api/customers/${customer.userId}`,{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
}
      );

      // ✅ AUTO LOGOUT + HOME REDIRECT
      localStorage.clear();
      navigate("/", { replace: true }); //replace means ,it will replace current page with the "/" page
      window.location.reload();

    } catch (err) {
      console.error(err);
      alert("Failed to delete account");
    }
  };

  return (
    <>
      {/* MAIN CONTENT */}
      <MostUsedServices />
      <ServiceIcons />

      <br /><br />

      {/* UPDATE LINK */}
      <p
        className="text-center text-primary"
        style={{ cursor: "pointer" }}
        onClick={() => navigate("/update-customer")}
      >
        Update My Account
      </p>

      {/* DELETE LINK */}
      <p
        className="text-center text-danger fw-bold"
        style={{ cursor: "pointer" }}
        onClick={deleteAccount}
      >
        Delete My Account
      </p>
    </>
  );
}
