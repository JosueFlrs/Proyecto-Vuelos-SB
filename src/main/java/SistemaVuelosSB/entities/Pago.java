package SistemaVuelosSB.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

/**
 * Entidad base transaccional que modela los datos fundamentales de un desembolso monetario.
 * <p>
 * Implementa una estrategia de herencia conjunta (InheritanceType.JOINED), sirviendo como la
 * tabla padre de la cual derivarán modalidades específicas de abono o liquidación financiera.
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "pago")
@Inheritance(strategy = InheritanceType.JOINED)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Pago extends Base{

    /** Número identificador único de la transacción financiera. */
    @Column(name = "pago_numero")
    protected Integer numeroPago;

    /** Monto o cuantía económica total liquidada en la operación. */
    @Column(name = "pago_cantidad")
    protected Integer cantidadPago;
}