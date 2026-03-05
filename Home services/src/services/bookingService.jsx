import axios from "axios";

const BASE_URL = "http://localhost:8080/api/bookings";

export const createBooking = (payload) => {
  return axios.post(BASE_URL, payload,{ 
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`
  }
});
};
