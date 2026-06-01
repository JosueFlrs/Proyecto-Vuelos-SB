package SistemaVuelosSB.repositories;

import SistemaVuelosSB.entities.Reserva;

/**
 * Repositorio JPA especializado para la gestión de persistencia de entidades {@link Reserva}.
 * <p>
 * Provee los mecanismos de acceso de datos para consolidar, listar o cancelar transacciones de pasajes.
 * </p>
 *
 * @author Josue Flores
 */
public interface ReservaRepository extends BaseRepository<Reserva, Long>{
}