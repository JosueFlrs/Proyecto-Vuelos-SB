import React, { useEffect, useState } from 'react';
import ReservaService from '../services/ReservaService';
import { useSearchParams } from 'react-router-dom';
import { useNavigate, Link } from 'react-router-dom';

export const MisvuelosComponent = () => {
    const [reservas, setReservas] = useState([]);

    useEffect(() => {
        ReservaService.getAllReservas().then((response) => {
            setReservas(Array.isArray(response.data)
                ? response.data
                : response.data.content || []);
            console.log(response.data);
        }).catch(error => {
            console.log(error)
        })
    }, [])

    return (
        <div style={{ backgroundColor: '#0a192f', minHeight: '100vh', color: 'white' }} className="py-5">
            <div className="container">
                <div className="row justify-content-center">
                    <div className="col-12 col-md-8 col-lg-6">
                        {reservas.map((reserva) => (
                            <div key={reserva.vueloReservado.vueloId} style={{ backgroundColor: '#112240' }} className="card shadow border-0 rounded-4 mb-4 text-white">

                                <div className="card-body p-3">

                                    <h2 className="fw-bold text-center mb-3">
                                        ✈ Vuelo {reserva.vueloReservado.numeroVuelo}
                                    </h2>

                                    <div className="row mb-2">

                                        <div className="col-6">
                                            <p className="mb-0 small text-light opacity-75">
                                                <strong>Aerolínea:</strong>{" "}
                                                {reserva.vueloReservado.aerolinea.nombreAerolinea}
                                            </p>
                                        </div>

                                        <div className="col-6 text-end">
                                            <p className="mb-0 small text-light opacity-75">
                                                <strong>Fecha:</strong>{" "}
                                                {new Date(
                                                    reserva.vueloReservado.fecha.fecha
                                                ).toLocaleDateString()}
                                            </p>
                                        </div>

                                    </div>

                                    <div className="row">

                                        <div className="col-6">
                                            <p className="mb-0 small text-light opacity-75">
                                                <strong>Destino:</strong>{" "}
                                                {reserva.vueloReservado.aeropuertos?.[0]?.ciudad?.nombreCiudad}
                                            </p>
                                        </div>

                                        <div className="col-6 text-end">
                                            <p className="mb-0 small text-light opacity-75">
                                                <strong>Aeropuerto:</strong>{" "}
                                                {reserva.vueloReservado.aeropuertos?.[0]?.nombreAeropuerto}
                                            </p>
                                        </div>

                                    </div>

                                </div>

                                <div style={{ backgroundColor: '#0b162c' }} className="border-top border-secondary px-3 py-2 rounded-bottom-4">

                                    <div className="d-flex justify-content-between align-items-center">

                                        <h3 className="fw-bold text-info m-0">
                                            ${reserva.vueloReservado.tarifas?.[0]?.precioTarifa}
                                        </h3>

                                    </div>

                                </div>

                            </div>

                        ))}
                    </div>
                </div>
            </div>
        </div>
    )
}