import electrical from "../assets/electrical.jpg";
import appliance from "../assets/appliance.jpg";
import { Link } from "react-router-dom";

export default function MostUsedServices() {
  return (
    <div className="container mt-5">
      <h3 className="fw-bold mb-4">MOST USED SERVICES </h3>

      

      <div className="row g-4">
        <div className="col-md-6">
          <div className="card border-0 shadow-sm rounded-4">
             <Link
      to={"/service/electrician"}
      className="text-decoration-none text-dark small-service-icon">
           <img src={electrical} className="card-img-top rounded-4 service-img"/>
            <div className="card-body text-center fw-semibold">
              ELECTRICAL SERVICE
            </div>
      </Link>
          </div>
        </div>

        <div className="col-md-6">
          <div className="card border-0 shadow-sm rounded-4">
             <Link
      to={"/service/acservice"}
      className="text-decoration-none text-dark small-service-icon">
            <img src={appliance} className="card-img-top rounded-4 service-img" />
            <div className="card-body text-center fw-semibold">
              AC SERVICE
            </div>
    </Link>
          </div>
        </div>
      </div>
    </div>
  );
}
