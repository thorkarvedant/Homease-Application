import axios from "axios";

export const customerLogin = (loginData) => {
  return axios.post("http://localhost:8080/api/customers/login", loginData,{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
});
};
