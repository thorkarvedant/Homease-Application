export default function Welcome() {
  return (
    <div
      style={{
        minHeight: "100vh",
        backgroundImage:
          "url('https://images.unsplash.com/photo-1600585154340-be6161a56a0c')",
        backgroundSize: "cover",
        backgroundPosition: "center",
        backgroundRepeat: "no-repeat",
      }}
    >
      {/* Overlay */}
      <div
        style={{
          backgroundColor: "rgba(0,0,0,0.6)",
          minHeight: "100vh",
        }}
        className="d-flex align-items-center"
      >
        <div className="container text-white">

          {/* Title */}
          <h1 className="fw-bold mb-3 text-center">
            Welcome to Homi Care
          </h1>

          <p className="text-center fs-5 mb-5">
            Reliable home services at your doorstep.  
            Skilled professionals • Trusted service • Affordable pricing
          </p>

          {/* Services */}
          <div className="row text-center g-4">

            <div className="col-6 col-md-3">
              <img
                src="https://cdn-icons-png.flaticon.com/512/2961/2961963.png"
                alt="Plumber"
                width="60"
                className="mb-3"
              />
              <h6>Plumbing</h6>
              <p className="small">
                Leak fixing, pipe fitting, bathroom repairs
              </p>
            </div>

            <div className="col-6 col-md-3">
              <img
                src="https://cdn-icons-png.flaticon.com/512/1046/1046857.png"
                alt="Electrician"
                width="60"
                className="mb-3"
              />
              <h6>Electrical</h6>
              <p className="small">
                Wiring, switches, lights & power issues
              </p>
            </div>

            <div className="col-6 col-md-3">
              <img
                src="https://cdn-icons-png.flaticon.com/512/2917/2917995.png"
                alt="Cleaning"
                width="60"
                className="mb-3"
              />
              <h6>Cleaning</h6>
              <p className="small">
                Home, kitchen, bathroom & deep cleaning
              </p>
            </div>

            <div className="col-6 col-md-3">
              <img
                src="https://cdn-icons-png.flaticon.com/512/2933/2933920.png"
                alt="AC Service"
                width="60"
                className="mb-3"
              />
              <h6>AC Service</h6>
              <p className="small">
                Installation, repair & maintenance
              </p>
            </div>

          </div>

          {/* Footer text */}
          <p className="text-center mt-5 small text-white">
            and many more.....
          </p>
          <p className="text-center mt-5 small text-white">
            Trusted professionals • On-time service • Customer satisfaction guaranteed
          </p>

        </div>
      </div>
    </div>
  );
}
