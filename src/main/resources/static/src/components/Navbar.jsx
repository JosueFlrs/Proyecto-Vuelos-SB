import { Link, useLocation } from 'react-router-dom';
import logo from "../assets/logo.png";

function Navbar() {
  const location = useLocation();

  const navStyle = {
    background: 'rgba(10, 25, 47, 0.85)',
    backdropFilter: 'blur(10px)',
    borderBottom: '1px solid rgba(100, 255, 218, 0.1)',
    position: 'sticky',
    top: 0,
    zIndex: 1000
  };

  return (
    <nav style={navStyle} className="py-2 px-4">
      <div className="container d-flex justify-content-between align-items-center">
        <Link to="/" className="d-flex align-items-center text-decoration-none">
          <div className="p-2">
            <img src={logo} alt="Fleck" height="30" />
          </div>
          <h4 className="fw-bold m-0 text-white" style={{ letterSpacing: '1px' }}>Fleck</h4>
        </Link>

        <div className="d-flex gap-2">
          <Link to="/" className={`btn rounded-pill px-4 transition-all ${location.pathname === '/' ? 'btn-info' : 'text-white'}`}>
            Explorar
          </Link>
          <Link to="/mis-vuelos" className={`btn rounded-pill px-4 transition-all ${location.pathname === '/mis-vuelos' ? 'btn-info' : 'text-white'}`}>
            Mis Viajes
          </Link>
        </div>
      </div>
    </nav>
  );
}

export default Navbar;