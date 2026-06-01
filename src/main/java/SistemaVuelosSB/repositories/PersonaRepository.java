package SistemaVuelosSB.repositories;

import SistemaVuelosSB.entities.Persona;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA especializado para la gestión de persistencia de entidades {@link Persona}.
 * <p>
 * Al interactuar con una entidad configurada bajo la estrategia de herencia JOINED,
 * Spring Data resuelve automáticamente los mapeos de la tabla base compartida.
 * </p>
 *
 * @author Josue Flores
 */
@Repository
public interface PersonaRepository extends BaseRepository<Persona, Long>{
}