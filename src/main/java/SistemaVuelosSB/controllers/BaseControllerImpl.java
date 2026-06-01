package SistemaVuelosSB.controllers;

import SistemaVuelosSB.entities.Base;
import SistemaVuelosSB.services.BaseServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;

/**
 * Clase abstracta que implementa la interfaz {@link BaseController} encargada de
 * centralizar y resolver de manera genérica el ruteo de peticiones HTTP (GET, POST, PUT, DELETE).
 * <p>
 * Delega la ejecución directa de las operaciones lógicas a una clase de servicio
 * que extiende la funcionalidad básica de {@link BaseServiceImpl}.
 * </p>
 *
 * @param <E> Tipo de entidad bajo la estructura del modelo {@link Base}.
 * @param <S> Implementación concreta del servicio asignado a procesar la entidad.
 * @author Josue Flores
 */
public abstract class BaseControllerImpl<E extends Base, S extends BaseServiceImpl<E,Long>> implements BaseController<E, Long> {

    /** Instancia del servicio genérico inyectado de forma automatizada para procesar los requests. */
    @Autowired
    protected S servicio;

    /**
     * Atiende peticiones HTTP GET para retornar todos los registros disponibles de la entidad.
     *
     * @return {@link ResponseEntity} con la lista completa de elementos o una respuesta JSON de error.
     */
    @GetMapping("")
    public ResponseEntity<?> getAll(){
        try {
            return ResponseEntity.status(HttpStatus.OK).body(servicio.findAll());
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("{\"error\":\"Error, por favor intente más tarde.\"}");
        }
    }

    /**
     * Atiende peticiones HTTP GET para obtener un subconjunto de entidades de forma paginada.
     *
     * @param pageable Estructura provista por Spring con los índices de página y tamaños requeridos.
     * @return {@link ResponseEntity} con la página resultante o un mensaje JSON indicando error.
     */
    @GetMapping("/paged")
    public ResponseEntity<?> getAll(Pageable pageable){
        try {
            return ResponseEntity.status(HttpStatus.OK).body(servicio.findAll(pageable));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("{\"error\":\"Error, por favor intente más tarde.\"}");
        }
    }

    /**
     * Atiende peticiones HTTP GET destinadas a recuperar una entidad individual por medio de su ID.
     *
     * @param id Identificador clave primaria del registro en la base de datos.
     * @return {@link ResponseEntity} conteniendo la entidad hallada o un estado HTTP Not Found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable Long id){
        try {
            return ResponseEntity.status(HttpStatus.OK).body(servicio.findById(id));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("{\"error\":\"Error, por favor intente más tarde.\"}");
        }
    }

    /**
     * Atiende peticiones HTTP POST orientadas a dar de alta una nueva instancia de la entidad.
     *
     * @param entity Cuerpo JSON de la entidad recibido en la petición REST.
     * @return {@link ResponseEntity} con los datos de la entidad guardada o un estado HTTP Bad Request.
     */
    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody E entity){
        try {
            return ResponseEntity.status(HttpStatus.OK).body(servicio.save(entity));
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("{\"error\":\"Error, por favor intente más tarde.\"}");
        }
    }

    /**
     * Atiende peticiones HTTP PUT para aplicar cambios generales sobre una entidad específica.
     *
     * @param id     Identificador único de la entidad que sufrirá las modificaciones.
     * @param entity Parámetro que incluye la nueva estructura de propiedades a actualizar.
     * @return {@link ResponseEntity} con la entidad actualizada en caso de éxito.
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody E entity){
        try {
            return ResponseEntity.status(HttpStatus.OK).body(servicio.update(id, entity));
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("{\"error\":\"Error, por favor intente más tarde.\"}");
        }
    }

    /**
     * Atiende peticiones HTTP DELETE para remover permanentemente una entidad del repositorio.
     *
     * @param id Identificador de la entidad que se requiere eliminar.
     * @return {@link ResponseEntity} con estado No Content si la operación concluye adecuadamente.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        try {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(servicio.delete(id));
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("{\"error\":\"Error, por favor intente más tarde.\"}");
        }
    }
}