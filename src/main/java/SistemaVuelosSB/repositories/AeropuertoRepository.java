package SistemaVuelosSB.repositories;

import SistemaVuelosSB.entities.Aeropuerto;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA especializado para la gestión de persistencia de entidades {@link Aeropuerto}.
 * <p>
 * Provee la abstracción de acceso a datos para las terminales aéreas registradas en el sistema.
 * </p>
 *
 * @author Josue Flores
 */
@Repository
public interface AeropuertoRepository extends BaseRepository<Aeropuerto, Long>{
}