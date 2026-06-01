package SistemaVuelosSB.repositories;

import SistemaVuelosSB.entities.Fecha;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA especializado para la gestión de persistencia de entidades {@link Fecha}.
 * <p>
 * Permite realizar búsquedas y validaciones basadas en los registros de calendarios de vuelos.
 * </p>
 *
 * @author Josue Flores
 */
@Repository
public interface FechaRepository extends BaseRepository<Fecha, Long>{
}