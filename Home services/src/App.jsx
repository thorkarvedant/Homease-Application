import Navbar from "./components/Navbar";
import { Routes, Route } from "react-router-dom";
import LoginModal from "./components/LoginModal";
import Footer from "./components/Footer";
import AboutUs from "./pages/AboutUs";
import Welcome from "./pages/Welcome";
import Admin from "./pages/Admin";
import Vendor from "./pages/Vendor";
import Customer from "./pages/Customer";
import CustomerRegister from "./pages/CustomerRegister";
import VendorRegister from "./pages/VendorRegister";
import UpcomingServices from "./pages/UpcomingServices";
import { useState, useEffect } from "react";
import ServiceTemplate from "./pages/ServiceTemplate";
import UpdateCustomer from "./pages/UpdateCustomer";
import UpdateVendor from "./pages/UpdateVendor";


export default function App() {
  const [upcomingServices, setUpcomingServices] = useState([]);
  const [loggedUser, setLoggedUser] = useState(null);

  useEffect(() => {
    const user = localStorage.getItem("loggedUser");
    if (user) {
      setLoggedUser(JSON.parse(user));
    }
  }, []);


  return (
    <>
      {/* Always visible */}
      {/* Page switching */}
      <Navbar loggedUser={loggedUser} setLoggedUser={setLoggedUser}/>
      <LoginModal setLoggedUser={setLoggedUser}/>
      
      <Routes>
        <Route path="/" element={ 
          <>
        <Welcome/>
         </>
        } />
        
        <Route path="/about" element={<AboutUs />} />
        <Route path="/customer" element={<Customer />} />
        <Route path="/admin" element={<Admin />} />
        <Route path="/vendor" element={<Vendor />} />
        <Route path="/CustomerRegister" element={<CustomerRegister />} />
        <Route path="/VendorRegister" element={<VendorRegister />} />
        <Route path="/update-customer" element={<UpdateCustomer />} />
        <Route path="/update-vendor" element={<UpdateVendor />} />
        <Route
  path="/upcoming-services"
  element={
    <UpcomingServices
      upcomingServices={upcomingServices}
      setUpcomingServices={setUpcomingServices}
    />
  }
/>

<Route
  path="/service/:serviceType"
  element={
    <ServiceTemplate
      upcomingServices={upcomingServices}
      setUpcomingServices={setUpcomingServices}
    />
  }
/>
      </Routes>
         <Footer />
    </>
  );
}
