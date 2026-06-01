package SistemaVuelosSB.repositories;

import SistemaVuelosSB.entities.Avion;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA especializado para la gestión de persistencia de entidades {@link Avion}.
 * <p>
 * Resuelve las consultas y el estado de almacenamiento de la flota de aeronaves.
 * </p>
 *
 * @author Josue Flores
 */
@Repository
public interface AvionRepository extends BaseRepository<Avion, Long>{
}