import {
  FaCalendarAlt,
  FaUserCheck,
  FaShieldAlt,
  FaTags,
  FaCreditCard,
  FaHeadset,
  FaFacebookF,
  FaTwitter,
  FaInstagram,
  FaLinkedinIn,
  FaYoutube
} from "react-icons/fa";

export default function Footer() {
  return (
    <footer className="bg-light pt-5 mt-5">
      {/* WHY SECTION */}
      <div className="container text-center mb-5">
        <h4 className="fw-bold mb-4">WHY Homi SERVICES?</h4>

        <div className="row text-center">
          <FooterIcon icon={<FaCalendarAlt />} text="ON DEMAND / SCHEDULED" />
          <FooterIcon icon={<FaUserCheck />} text="VERIFIED PARTNERS" />
          <FooterIcon icon={<FaShieldAlt />} text="SERVICE WARRANTY" />
          <FooterIcon icon={<FaTags />} text="TRANSPARENT PRICING" />
          <FooterIcon icon={<FaCreditCard />} text="ONLINE PAYMENTS" />
          <FooterIcon icon={<FaHeadset />} text="SUPPORT" />
        </div>
      </div>

      {/* LINKS SECTION */}
      <div className="container border-top pt-4">
        <h6 className="fw-bold">PUNE</h6>
        <p className="text-muted small">
          WAKAD | CHINCHWAD | RAVET | BALEWADI | BANER | KARJAT | KARVE NAGAR | VIMAN NAGAR | UNDRI
        </p>
        <p>Contact Us : +91 587412984233 / 54668464468</p>

      </div>

      {/* BOTTOM */}
      <div className="container border-top pt-4 pb-3">
        <div className="row align-items-center">
          <div className="col-md-8 text-muted small">
            Homi care connects you to experts around you for home maintenance, repairs, lifestyle,
            utility and more. Schedule services at your convenience and enjoy hassle-free living.
          </div>

        </div>
      </div>

      <div className="text-center text-muted small py-3 border-top">
        © 2025 Homi care Private Limited
      </div>
    </footer>
  );
}

/* Reusable helpers */

function FooterIcon({ icon, text }) {
  return (
    <div className="col-6 col-md-2 mb-4">
      <div className="fs-3 mb-2">{icon}</div>
      <p className="fw-semibold small">{text}</p>
    </div>
  );
}

function Social({ icon }) {
  return (
    <div className="border rounded-circle p-2 text-muted">
      {icon}
    </div>
  );
}
