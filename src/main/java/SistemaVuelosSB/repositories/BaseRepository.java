package SistemaVuelosSB.repositories;

import SistemaVuelosSB.entities.Base;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;

/**
 * Interfaz repositorio genérica e intermedia que hereda las capacidades completas de {@link JpaRepository}.
 * <p>
 * La anotación {@link NoRepositoryBean} evita que Spring Boot intente instanciar este repositorio
 * de manera directa, sirviendo puramente como una plantilla estructural para los repositorios hijos.
 * </p>
 *
 * @param <E>  Tipo de entidad de dominio que extiende de {@link Base}.
 * @param <ID> Tipo de dato de la clave primaria serializable de la entidad.
 * @author Josue Flores
 */
@NoRepositoryBean
public interface BaseRepository<E extends Base, ID extends Serializable> extends JpaRepository<E,ID> {
}