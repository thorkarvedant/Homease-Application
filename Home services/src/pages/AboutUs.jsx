import { Link } from "react-router-dom";
export default function AboutUs() {
  return (
    <div className="container my-5">

      {/* Title */}
      <h2 className="fw-bold mb-4">About Us</h2>

      {/* Intro */}
      <p>
        Homi Care brings the best of experts in home services, home maintenance,
        appliance repairs, utility services, lifestyle, beauty, and medical
        services right to your doorstep. Our platform is designed from a
        customer-first perspective, ensuring convenience, reliability, and
        quality in every service we deliver.
      </p>

      <p>
        Our wide range of services includes Electrician, Plumber, Carpenter,
        Painter, AC Mechanic, Cleaning Services, Salon & Beauty Services,
        Appliance Repairs, Medical Services, and many other local professional
        services. We continuously expand our service network to serve you
        better.
      </p>

      {/* Section */}
      <h4 className="fw-bold mt-5">How does Homi Care help you?</h4>
      <ul>
        <li>No more searching for reliable service experts</li>
        <li>No follow-ups after booking – we manage everything</li>
        <li>Transparent pricing with no bargaining</li>
        <li>Paperless process with digital invoices</li>
        <li>Service warranty for complete peace of mind</li>
      </ul>

      {/* Section */}
      <h4 className="fw-bold mt-4">How do we provide expert services?</h4>
      <ul>
        <li>Verified and experienced service professionals</li>
        <li>Upfront pricing and service transparency</li>
        <li>Easy-to-use platform that saves time</li>
        <li>Multiple secure payment options</li>
        <li>24/7 customer support</li>
      </ul>

      {/* Countries */}
      <h4 className="fw-bold mt-5">Our Presence</h4>

      <h6 className="fw-semibold mt-3">Pune</h6>
      <p>
         WAKAD , CHINCHWAD , RAVET , BALEWADI , BANER , KARJAT , KARVE NAGAR , VIMAN NAGAR , UNDRI.
      </p>

      {/* Closing */}
      <p className="mt-4">
        With a strong service provider network, flexible pricing, and service
        guarantee, Homi Care ensures complete customer satisfaction. Our goal is
        simple: to make your life easier.
      </p>

      <p className="fw-semibold">
        Homi Care – Uncomplicate Life.
      </p>

      <p className="mt-3">
        For any queries, contact our Customer Care at
        <strong> +91 860 662 2277 </strong>
        or email us at
        <strong> support@homicare.com</strong>
      </p>
    </div>
  );
}
