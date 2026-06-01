package SistemaVuelosSB.controllers;

import SistemaVuelosSB.entities.Base;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.io.Serializable;

/**
 * Interfaz genérica que define el contrato estructural para la capa de controladores REST.
 * <p>
 * Establece los métodos estandarizados necesarios para responder a las peticiones
 * HTTP asociadas a las operaciones CRUD.
 * </p>
 *
 * @param <E>  Tipo de entidad que extiende de {@link Base}.
 * @param <ID> Tipo de dato del identificador primario (Serializable).
 * @author Josue Flores
 */
public interface BaseController<E extends Base, ID extends Serializable>{

    /**
     * Recupera la lista completa de todas las entidades del tipo E.
     *
     * @return {@link ResponseEntity} conteniendo la lista de elementos y el estado HTTP OK.
     */
    public ResponseEntity<?> getAll();

    /**
     * Recupera un listado paginado de las entidades según las propiedades de la petición.
     *
     * @param pageable Parámetros de paginación (número de página, cantidad y ordenamiento).
     * @return {@link ResponseEntity} conteniendo el segmento de la lista de elementos.
     */
    public ResponseEntity<?> getAll(Pageable pageable);

    /**
     * Obtiene una única entidad del tipo E de acuerdo a su identificador único.
     *
     * @param id Identificador clave primaria del registro a buscar.
     * @return {@link ResponseEntity} con la entidad localizada.
     */
    public ResponseEntity<?> getOne(@PathVariable ID id);

    /**
     * Almacena y da de alta una nueva entidad recibida en el cuerpo de la petición.
     *
     * @param entity Instancia de la entidad a persistir.
     * @return {@link ResponseEntity} con el objeto guardado y estado HTTP OK.
     */
    public ResponseEntity<?> save(@RequestBody E entity);

    /**
     * Modifica las propiedades de un registro existente mapeado por su identificador.
     *
     * @param id     Identificador de la entidad que se requiere actualizar.
     * @param entity Instancia de la estructura que posee los datos modificados.
     * @return {@link ResponseEntity} con la entidad actualizada en la base de datos.
     */
    public ResponseEntity<?> update(@PathVariable ID id, @RequestBody E entity);

    /**
     * Remueve físicamente un registro del sistema basándose en su identificador primario.
     *
     * @param id Identificador clave primaria de la entidad a dar de baja.
     * @return {@link ResponseEntity} con estado HTTP No Content en caso de completarse con éxito.
     */
    public ResponseEntity<?> delete(@PathVariable ID id);
}