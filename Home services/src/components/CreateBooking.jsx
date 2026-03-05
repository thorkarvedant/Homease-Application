import React from "react";
import { createBooking } from "./services/BookingService";

const CreateBooking = () => {

  const handleBooking = () => {
    createBooking(1, 1)
      .then(response => {
        alert("Booking created successfully");
        console.log(response.data);
      })
      .catch(error => {
        console.error("Booking failed", error);
        alert("Booking failed");
      });
  };

  return (
    <button 
      className="btn btn-primary"
      onClick={handleBooking}
    >
      Book Service
    </button>
  );
};

export default CreateBooking;
