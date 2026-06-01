package SistemaVuelosSB.repositories;

import SistemaVuelosSB.entities.Aerolinea;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA especializado para la gestión de persistencia de entidades {@link Aerolinea}.
 * <p>
 * Al heredar de {@link BaseRepository}, cuenta de forma automática con todos los métodos
 * estándar del ciclo de vida CRUD y consultas avanzadas de Spring Data JPA.
 * </p>
 *
 * @author Josue Flores
 */
@Repository
public interface AerolineaRepository extends BaseRepository<Aerolinea, Long>{
}