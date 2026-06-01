package SistemaVuelosSB.repositories;

import SistemaVuelosSB.entities.Ciudad;
import SistemaVuelosSB.entities.Vuelo;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA especializado para la gestión de persistencia de entidades {@link Vuelo}.
 * <p>
 * Incorpora consultas personalizadas mediante lenguaje JPQL para resolver dinámicamente
 * la búsqueda de itinerarios en base a criterios geográficos.
 * </p>
 *
 * @author Josue Flores
 */
@Repository
public interface VueloRepository extends BaseRepository<Vuelo, Long>{

    /**
     * Realiza una búsqueda avanzada de vuelos filtrando de forma unívoca por el nombre
     * oficial de la ciudad de destino asociada a sus aeropuertos.
     *
     * @param filtro Nombre textual de la ciudad que se desea buscar como destino.
     * @return Una {@link List} que contiene las entidades de vuelos que coinciden con el criterio.
     */
    @Query(value = "SELECT DISTINCT v FROM Vuelo v JOIN v.aeropuertos ap WHERE ap.ciudad.nombreCiudad = :filtro")
    List<Vuelo> search(@Param("filtro") String filtro);

}