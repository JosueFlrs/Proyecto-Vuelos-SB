package SistemaVuelosSB.repositories;

import SistemaVuelosSB.entities.Asiento;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA especializado para la gestión de persistencia de entidades {@link Asiento}.
 * <p>
 * Encargado de interactuar con el almacenamiento físico de las butacas de los aviones.
 * </p>
 *
 * @author Josue Flores
 */
@Repository
public interface AsientoRepository extends BaseRepository<Asiento, Long>{
}