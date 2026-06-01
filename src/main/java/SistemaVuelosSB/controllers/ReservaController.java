package SistemaVuelosSB.controllers;

import SistemaVuelosSB.dto.ReservaDTO;
import SistemaVuelosSB.entities.Reserva;
import SistemaVuelosSB.services.ReservaService;
import SistemaVuelosSB.services.ReservaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST especializado en publicar las acciones generales del flujo de {@link Reserva}.
 * <p>
 * Incorpora un endpoint específico para canalizar de forma segura la confirmación
 * y transaccionalidad de pasajes aéreos usando DTOs de datos.
 * </p>
 *
 * @author Josue Flores
 */
@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping(path = "api/v1/reservas")
public class ReservaController extends BaseControllerImpl<Reserva, ReservaServiceImpl>{

    @Autowired
    private ReservaService reservaService;

    /**
     * Endpoint personalizado que atiende llamadas HTTP POST orientadas a procesar
     * la consolidación de un viaje aéreo.
     *
     * @param dto Parámetro estructurado con la información requerida del pasajero, pago y vuelo.
     * @return {@link ResponseEntity} conteniendo el objeto Reserva unificado o un Bad Request JSON con el error.
     */
    @PostMapping("/crear")
    public ResponseEntity<?> crearReserva(@RequestBody ReservaDTO dto) {
        try {
            Reserva reserva = reservaService.crearReserva(dto);
            return ResponseEntity.status(HttpStatus.OK).body(reserva);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}