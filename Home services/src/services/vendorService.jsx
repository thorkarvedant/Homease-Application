import axios from "axios";

export const getVendorsByServiceType = (serviceType) => {
  return axios.get(
    `http://localhost:8080/api/vendors/service-type/${serviceType}`,{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
}
  );
};
