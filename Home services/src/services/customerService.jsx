import axios from "axios";

const BASE_URL = "http://localhost:8080/api/customers";

export const registerCustomer = (customerData) => {
  return axios.post(BASE_URL, customerData,{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
});
};
