package SistemaVuelosSB.controllers;

import SistemaVuelosSB.entities.Vuelo;
import SistemaVuelosSB.services.VueloServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST que habilita las rutas operacionales referentes a la gestión de {@link Vuelo}.
 * <p>
 * Añade soporte para procesamiento de consultas personalizadas por filtros de destino desde el cliente.
 * </p>
 *
 * @author Josue Flores
 */
@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping(path = "api/v1/vuelos")
public class VueloController extends BaseControllerImpl<Vuelo, VueloServiceImpl>{

    /**
     * Filtra e inspecciona el catálogo de vuelos basándose en un criterio de búsqueda textual.
     *
     * @param filtro Palabra clave (ej: nombre de ciudad destino) enviada en la URL como Query Parameter.
     * @return {@link ResponseEntity} con la lista de vuelos que matchean el criterio o un estado Not Found.
     */
    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam String filtro){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(servicio.search(filtro));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}