package SistemaVuelosSB.services;

import SistemaVuelosSB.dto.ReservaDTO;
import SistemaVuelosSB.entities.Reserva;

/**
 * Interfaz de servicio especializada en gestionar las transacciones de negocio
 * de las reservas de pasajes aéreos.
 * * @author Josue Flores
 */
public interface ReservaService extends BaseService<Reserva, Long>{

    /**
     * Procesa y da de alta una nueva reserva de vuelo a partir de los datos provistos en un DTO.
     *
     * @param dto El Data Transfer Object conteniendo los datos del pasajero, método de pago y el vuelo.
     * @return La entidad {@link Reserva} persistida y procesada con éxito.
     * @throws Exception Si ocurre algún error en la búsqueda del vuelo o al almacenar las entidades relacionadas.
     */
    Reserva crearReserva(ReservaDTO dto) throws Exception;
}