import React, { useEffect, useState } from 'react'
import VueloService from '../services/VueloService';
import { useSearchParams } from 'react-router-dom';
import { useNavigate, Link } from 'react-router-dom';

export const ListVuelosComponent = () => {
  const navigate = useNavigate();
  const [searchParams] = useSearchParams();
  const filtro = searchParams.get("filtro");
  const [vuelos, setVuelos] = useState([]);

  useEffect(() => {
    if (!filtro) return;
    VueloService.searchVuelos(filtro).then((response) => {
      setVuelos(Array.isArray(response.data)
        ? response.data
        : response.data.content || []);
      console.log(response.data);
    }).catch(error => {
      console.log(error)
    })
  }, [filtro])

  return (
    <div style={{ backgroundColor: '#020c1b', minHeight: '100vh' }} className="py-5">
      <div className="container">
        <div className="row g-4">
          {vuelos.map((vuelo) => (
            <div className="col-12" key={vuelo.id}>
              <div style={{ background: '#0a192f', borderRadius: '25px', overflow: 'hidden' }} className="d-flex flex-column flex-md-row shadow-sm border border-secondary">
                {/* LADO IZQUIERDO: RUTA */}
                <div className="p-4 flex-grow-1 border-end border-secondary border-dashed">
                  <div className="d-flex justify-content-between align-items-center mb-4">
                    <span className="badge rounded-pill bg-info text-dark px-3">{vuelo.aerolinea?.nombreAerolinea}</span>
                    <span className="text-secondary small">Vuelo {vuelo.numeroVuelo}</span>
                  </div>

                  <div className="d-flex align-items-center justify-content-between px-md-5">
                    <div className="text-center">
                      <h2 className="text-white mb-0">ORIG</h2>
                      <small className="text-secondary">Aeropuerto Local</small>
                    </div>

                    <div className="flex-grow-1 px-4 text-center">
                      <div className="position-relative">
                        <hr className="text-info opacity-50" />
                        <div className="position-absolute top-50 start-50 translate-middle bg-info rounded-circle p-1">✈</div>
                      </div>
                    </div>

                    <div className="text-center">
                      <h2 className="text-white mb-0">{vuelo.aeropuertos?.[0]?.ciudad?.nombreCiudad.substring(0, 4).toUpperCase()}</h2>
                      <small className="text-secondary">{vuelo.aeropuertos?.[0]?.nombreAeropuerto}</small>
                    </div>
                  </div>
                </div>

                {/* LADO DERECHO: PRECIO */}
                <div style={{ background: 'rgba(100, 255, 218, 0.05)', minWidth: '220px' }} className="p-4 d-flex flex-column justify-content-center text-center">
                  <p className="text-secondary mb-1">Precio por persona</p>
                  <h1 className="text-info fw-bold mb-3">${vuelo.tarifas?.[0]?.precioTarifa}</h1>
                  <Link to={`/reserva/${vuelo.id}`} className="btn btn-outline-info rounded-pill fw-bold">
                    RESERVAR
                  </Link>
                </div>
              </div>
            </div>
          ))}
        </div>
      </div>
    </div>
  )
}

export default ListVuelosComponent;