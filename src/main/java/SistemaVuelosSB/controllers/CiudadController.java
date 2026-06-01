package SistemaVuelosSB.controllers;

import SistemaVuelosSB.entities.Ciudad;
import SistemaVuelosSB.services.CiudadServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST encargado de habilitar los accesos y endpoints públicos
 * de la API para administrar los registros de localidades o {@link Ciudad}.
 *
 * @author Josue Flores
 */
@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping(path = "api/v1/ciudades")
public class CiudadController extends BaseControllerImpl<Ciudad, CiudadServiceImpl>{
}