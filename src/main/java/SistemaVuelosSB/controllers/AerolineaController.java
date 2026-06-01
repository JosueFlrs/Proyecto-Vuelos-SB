package SistemaVuelosSB.controllers;

import SistemaVuelosSB.entities.Aerolinea;
import SistemaVuelosSB.services.AerolineaServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST encargado de exponer los endpoints de la API pública
 * para gestionar recursos de tipo {@link Aerolinea}.
 * <p>
 * Hereda toda la implementación de rutas HTTP estándar de la arquitectura base del proyecto.
 * </p>
 * * @author Josue Flores
 */
@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping(path = "api/v1/aerolineas")
public class AerolineaController extends BaseControllerImpl<Aerolinea, AerolineaServiceImpl>{
}