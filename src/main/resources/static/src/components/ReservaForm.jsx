import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import VueloService from "../services/VueloService";
import ReservaService from "../services/ReservaService";

function ReservaForm() {
  const navegar = useNavigate();
  const { id } = useParams();

  const [vuelo, establecerVuelo] = useState(null);

  const [datosFormulario, establecerDatosFormulario] = useState({
    nombre: "",
    apellido: "",
    dni: "",
    correoElectronico: "",
    numeroTarjeta: "",
    tipoTarjeta: "DEBITO"
  });

  useEffect(() => {
    VueloService.getVueloById(id)
      .then((respuesta) => {
        establecerVuelo(respuesta.data);
      })
      .catch((errorPeticion) => {
        console.log(errorPeticion);
      });
  }, [id]);

  const manejarCambio = (evento) => {
    const { name: nombreCampo, value: valorCampo } = evento.target;

    if (nombreCampo === "dni" || nombreCampo === "numeroTarjeta") {
      establecerDatosFormulario({
        ...datosFormulario,
        [nombreCampo]: valorCampo.replace(/\D/g, "")
      });
    } else {
      establecerDatosFormulario({
        ...datosFormulario,
        [nombreCampo]: valorCampo,
      });
    }
  };

  const manejarEnvio = async (evento) => {
    evento.preventDefault();

    const formularioActual = evento.currentTarget;
    if (!formularioActual.checkValidity()) {
      alert("Los campos deben ser completados correctamente");
      formularioActual.reportValidity();
      return;
    }

    const nuevaReserva = {
      nombre: datosFormulario.nombre.trim(),
      apellido: datosFormulario.apellido.trim(),
      dni: Number(datosFormulario.dni),
      correoElectronico: datosFormulario.correoElectronico.trim(),
      numeroTarjeta: datosFormulario.numeroTarjeta,
      tipoTarjeta: datosFormulario.tipoTarjeta,
      vueloId: Number(vuelo.id)
    };

    try {
      await ReservaService.createReserva(nuevaReserva);
      alert("Reserva Confirmada");
      navegar("/mis-vuelos");
    } catch (errorReserva) {
      console.log(errorReserva.response?.data || errorReserva);
      alert("Error en la reserva");
    }
  };

  if (!vuelo) {
    return (
      <div style={{ backgroundColor: '#020c1b', minHeight: '100vh' }} className="d-flex justify-content-center align-items-center">
        <h3 className="text-info fw-bold">Cargando tu experiencia...</h3>
      </div>
    );
  }

  return (
    <div style={{ backgroundColor: '#020c1b', minHeight: '100vh' }} className="text-white">
      <div className="container py-5">
        <div className="row g-5">

          <div className="col-lg-4">
            <div className="sticky-top" style={{ top: '100px' }}>
              <h2 className="fw-bold mb-4">Tu <span className="text-info">Viaje</span></h2>

              <div style={{ background: '#0a192f' }} className="p-4 rounded-4 border border-secondary shadow">

                <div className="mb-3">
                  <small className="text-secondary d-block fw-bold mb-1">AEROLÍNEA</small>
                  <span className="fs-5">{vuelo.aerolinea?.nombreAerolinea}</span>
                </div>

                <div className="mb-3">
                  <small className="text-secondary d-block fw-bold mb-1">VUELO</small>
                  <span className="fs-5">{vuelo.numeroVuelo}</span>
                </div>

                <div className="mb-3">
                  <small className="text-secondary d-block fw-bold mb-1">DESTINO</small>
                  <span className="fs-5">{vuelo.aeropuertos?.[0]?.ciudad?.nombreCiudad}</span>
                </div>

                <div className="mb-3">
                  <small className="text-secondary d-block fw-bold mb-1">FECHA</small>
                  <span className="fs-5">{new Date(vuelo.fecha?.fecha).toLocaleDateString()}</span>
                </div>

                <hr className="border-secondary my-4" />

                <div className="d-flex justify-content-between align-items-center">
                  <span className="fs-4">Total</span>
                  <span className="fs-2 fw-bold text-info">${vuelo.tarifas?.[0]?.precioTarifa}</span>
                </div>

              </div>
            </div>
          </div>

          <div className="col-lg-8">
            <div style={{ background: '#0a192f' }} className="p-4 p-md-5 rounded-5 border border-secondary shadow-sm">

              <h3 className="fw-bold mb-4">Información del Pasajero</h3>

              <form onSubmit={manejarEnvio} className="row g-4">

                <div className="col-md-6">
                  <label className="form-label text-secondary small fw-bold">NOMBRE</label>
                  <input
                    type="text"
                    className="form-control form-control-lg bg-dark text-white border-secondary rounded-3"
                    name="nombre"
                    minLength="2"
                    value={datosFormulario.nombre}
                    onChange={manejarCambio}
                    required
                  />
                </div>

                <div className="col-md-6">
                  <label className="form-label text-secondary small fw-bold">APELLIDO</label>
                  <input
                    type="text"
                    className="form-control form-control-lg bg-dark text-white border-secondary rounded-3"
                    name="apellido"
                    minLength="2"
                    value={datosFormulario.apellido}
                    onChange={manejarCambio}
                    required
                  />
                </div>

                <div className="col-md-6">
                  <label className="form-label text-secondary small fw-bold">DNI</label>
                  <input
                    type="text"
                    className="form-control form-control-lg bg-dark text-white border-secondary rounded-3"
                    name="dni"
                    pattern="\d{7,8}"
                    maxLength="8"
                    value={datosFormulario.dni}
                    onChange={manejarCambio}
                    required
                  />
                </div>

                <div className="col-md-6">
                  <label className="form-label text-secondary small fw-bold">CORREO ELECTRÓNICO</label>
                  <input
                    type="email"
                    className="form-control form-control-lg bg-dark text-white border-secondary rounded-3"
                    name="correoElectronico"
                    value={datosFormulario.correoElectronico}
                    onChange={manejarCambio}
                    required
                  />
                </div>

                <div className="col-12">
                  <hr className="border-secondary my-4" />
                  <h3 className="fw-bold mb-4">Método de Pago</h3>
                </div>

                <div className="col-md-8">
                  <label className="form-label text-secondary small fw-bold">NÚMERO DE TARJETA</label>
                  <input
                    type="text"
                    className="form-control form-control-lg bg-dark text-white border-secondary rounded-3"
                    name="numeroTarjeta"
                    pattern="\d{16}"
                    maxLength="16"
                    placeholder="1234 5678 9012 3456"
                    value={datosFormulario.numeroTarjeta}
                    onChange={manejarCambio}
                    required
                  />
                </div>

                <div className="col-md-4">
                  <label className="form-label text-secondary small fw-bold">TIPO</label>
                  <select
                    className="form-select form-select-lg bg-dark text-white border-secondary rounded-3"
                    name="tipoTarjeta"
                    value={datosFormulario.tipoTarjeta}
                    onChange={manejarCambio}
                    required
                  >
                    <option value="CREDITO">Crédito</option>
                    <option value="DEBITO">Débito</option>
                  </select>
                </div>

                <div className="col-12 mt-5">
                  <button type="submit" className="btn btn-info btn-lg w-100 rounded-pill fw-bold py-3 shadow-sm">
                    CONFIRMAR Y PAGAR
                  </button>
                </div>

              </form>
            </div>
          </div>

        </div>
      </div>
    </div>
  );
}

export default ReservaForm;