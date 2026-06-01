package SistemaVuelosSB.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

/**
 * Entidad de persistencia que formaliza y registra la separación de un lugar en un vuelo.
 * <p>
 * Conecta de manera relacional un {@link Vuelo} específico con un comprobante de {@link Pago}.
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Reserva extends Base{

    /** Localizador o número correlativo asignado a la reserva. */
    @Column(name = "reserva_numero")
    private Integer numeroReserva;

    /** Relación muchos a uno que asocia la reserva con su correspondiente vuelo programado. */
    @ManyToOne
    @JoinColumn(name = "vuelo_fk")
    private Vuelo vueloReservado;

    /** Relación uno a uno que vincula la reserva con la transacción financiera de pago efectuada. */
    @OneToOne
    @JoinColumn(name = "pago_fk")
    private Pago pago;
}