package SistemaVuelosSB.repositories;

import SistemaVuelosSB.entities.Ciudad;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA especializado para la gestión de persistencia de entidades {@link Ciudad}.
 * <p>
 * Administra el acceso a datos para los catálogos de destinos y localizaciones geográficas.
 * </p>
 *
 * @author Josue Flores
 */
@Repository
public interface CiudadRepository extends BaseRepository<Ciudad, Long>{
}