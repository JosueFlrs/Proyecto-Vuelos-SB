package SistemaVuelosSB.controllers;

import SistemaVuelosSB.entities.Aeropuerto;
import SistemaVuelosSB.services.AeropuertoServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST que provee acceso externo mediante peticiones HTTP a los
 * servicios operativos de terminales aéreas o {@link Aeropuerto}.
 * * @author Josue Flores
 */
@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping(path = "api/v1/aeropuertos")
public class AeropuertoController extends BaseControllerImpl<Aeropuerto, AeropuertoServiceImpl>{
}