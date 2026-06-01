package SistemaVuelosSB.repositories;

import SistemaVuelosSB.entities.Piloto;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA especializado para la gestión de persistencia de entidades {@link Piloto}.
 * <p>
 * Permite administrar las búsquedas y asignaciones exclusivas del personal de comandancia aérea.
 * </p>
 *
 * @author Josue Flores
 */
@Repository
public interface PilotoRepository extends BaseRepository<Piloto, Long>{
}