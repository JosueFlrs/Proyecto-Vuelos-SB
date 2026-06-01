package SistemaVuelosSB.dto;

import SistemaVuelosSB.entities.TipoTarjeta;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Data Transfer Object (DTO) que encapsula la información necesaria requerida
 * para procesar y dar de alta una nueva reserva de vuelo desde el cliente web.
 * * @author Josue Flores
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservaDTO {

    /** Nombre del pasajero principal. */
    private String nombre;

    /** Apellido del pasajero principal. */
    private String apellido;

    /** Documento Nacional de Identidad del pasajero. */
    private int dni;

    /** Número completo de la tarjeta de crédito o débito utilizada para el pago. */
    private String numeroTarjeta;

    /** Tipo de tarjeta de pago financiera {@link TipoTarjeta}. */
    private TipoTarjeta tipoTarjeta;

    /** Dirección de correo electrónico de contacto para el envío del boleto. */
    private String correoElectronico;

    /** Identificador único del vuelo relacionado a la reserva. */
    private Long vueloId;
}