import React, { useState } from "react";
import "bootstrap/dist/css/bootstrap.min.css";
import "../styles/Reserva.css";
import { useNavigate } from 'react-router-dom'

export default function VueloSearch() {
  const [filtro, setFiltro] = useState("");

  const navigate = useNavigate();

  const handleBuscar = () => {
    if (!filtro) {
      alert("Debe seleccionar un destino");
      return;
    }

    navigate(`/vuelos?filtro=${encodeURIComponent(filtro)}`);
  };

  return (
    <div style={{ backgroundColor: '#020c1b', minHeight: '100vh' }} className="d-flex align-items-center">
      <div className="container">
        <div className="text-center mb-5">
          <h1 className="display-3 fw-bold text-white mb-3">¿Cuál es tu próximo <span className="text-info">Destino?</span></h1>
          <p className="text-secondary fs-5">Reserva experiencias, no solo vuelos.</p>
        </div>

        <div style={{ background: '#0a192f', border: '1px solid #112240' }} className="p-2 rounded-5 shadow-lg">
          <div className="row g-2 align-items-center p-3">
            <div className="col-md-9">
              <div className="input-group input-group-lg">
                <span className="input-group-text bg-transparent border-0 text-info">✈</span>
                <select
                  className="form-select bg-transparent text-white border-0 fs-4"
                  value={filtro}
                  onChange={(e) => setFiltro(e.target.value)}
                  style={{ outline: 'none', boxShadow: 'none' }}
                >
                  <option className="bg-dark" value="">
                    Seleccione un destino
                  </option>

                  <option className="bg-dark" value="Buenos Aires">
                    Buenos Aires
                  </option>

                  <option className="bg-dark" value="Mendoza">
                    Mendoza
                  </option>

                  <option className="bg-dark" value="Rio de Janeiro">
                    Río de Janeiro
                  </option>

                  <option className="bg-dark" value="Ciudad de Mexico">
                    Ciudad de México
                  </option>

                  <option className="bg-dark" value="Lima">
                    Lima
                  </option>

                  <option className="bg-dark" value="Madrid">
                    Madrid
                  </option>

                  <option className="bg-dark" value="Santiago de Chile">
                    Santiago de Chile
                  </option>
                </select>
              </div>
            </div>
            <div className="col-md-3">
              <button
                className="btn btn-info btn-lg w-100 rounded-pill py-3 fw-bold shadow-sm"
                onClick={handleBuscar}
              >
                BUSCAR AHORA
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}