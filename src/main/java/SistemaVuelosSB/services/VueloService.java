package SistemaVuelosSB.services;

import SistemaVuelosSB.entities.Vuelo;

import java.util.List;

/**
 * Interfaz de servicio de negocio especializada en resolver consultas,
 * filtrados y catálogos de ofertas de la entidad {@link Vuelo}.
 * * @author Josue Flores
 */
public interface VueloService extends BaseService<Vuelo, Long>{

    /**
     * Ejecuta una búsqueda personalizada en el inventario de vuelos disponibles
     * aplicando criterios de filtrado.
     *
     * @param filtro Cadena de texto que representa el criterio de búsqueda (ej. ciudad destino).
     * @return Una {@link List} con los vuelos que coinciden con el término.
     * @throws Exception Si hay fallos en la consulta del repositorio de datos.
     */
    List<Vuelo> search(String filtro) throws Exception;
}