package SistemaVuelosSB.controllers;

import SistemaVuelosSB.entities.Avion;
import SistemaVuelosSB.services.AvionServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST que expone los endpoints de la API pública para administrar
 * los recursos y operaciones de la entidad {@link Avion}.
 * <p>
 * Hereda de manera automática el abanico de rutas CRUD del controlador base.
 * </p>
 *
 * @author Josue Flores
 */
@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping(path = "api/v1/aviones")
public class AvionController extends BaseControllerImpl<Avion, AvionServiceImpl>{
}