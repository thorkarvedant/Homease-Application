import { Link } from "react-router-dom";
import {
  FaBolt,
  FaSink,
  FaSnowflake,
  FaTools,
  FaCut,
  FaTint
} from "react-icons/fa";

const services = [
  { icon: <FaBolt />, label: "ELECTRICIAN", path:"/service/electrician"},
  { icon: <FaSink />, label: "PLUMBER", path:"/service/plumber" },
  { icon: <FaSnowflake />, label: "AC SERVICE" , path:"/service/acservice"},
  { icon: <FaTools />, label: "CARPENTER" , path:"/service/carpenter"},
  { icon: <FaCut />, label: "SALON" , path:"/service/salon"},
  { icon: <FaTint />, label: "WATERPROOFING", path:"/service/waterprofing" },
];

export default function ServiceIcons() {
  return (
    <div className="container mt-5">
      <h4>
      <Link
    to="/upcoming-services"
    className="text-decoration-none text-dark row justify-content-center mb-5"
  >
    UPCOMING SERVICES
  </Link>
      </h4>
      <div className="row text-center g-4">
        {services.map((item, i) => (  //to get all objects from the array "services" and "i" means index
  <div key={i} className="col-6 col-md-3 col-lg-2 text-center">  
    <Link
      to={item.path}
      className="text-decoration-none text-dark small-service-icon"
    >
      <div className="fs-1 text-warning service-icon">{item.icon}</div>
      <p className="fw-semibold mt-2">{item.label}</p>
    </Link>
  </div>
))}
      </div>
    </div>
  );
}
