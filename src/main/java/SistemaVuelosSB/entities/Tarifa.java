package SistemaVuelosSB.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

/**
 * Entidad de persistencia que dictamina la estructura de costos asociada a un vuelo.
 * <p>
 * Desglosa los valores de base imponible, tributos e impuestos aplicados según
 * la clase de asiento elegida para el viaje.
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "tarifa")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Tarifa extends Base{

    /** Identificador numérico o código de la tarifa. */
    @Column(name = "tarifa_numero")
    private int numeroTarifa;

    /** Monto correspondiente a las tasas aeroportuarias e impuestos del pasaje. */
    @Column(name = "tarifa_impuesto")
    private int impuestoTarifa;

    /** Precio base neto asignado al pasaje de avión. */
    @Column(name = "tarifa_precio")
    private int precioTarifa;

    /** Categoría de servicio y comodidad vinculada a la tarifa {@link Clase}. */
    @Enumerated(EnumType.STRING)
    private Clase claseTarifa;

    /** * Relación muchos a uno que conecta la tarifa con su respectivo vuelo programado.
     * Utiliza {@link JsonBackReference} para evitar ciclos infinitos de serialización JSON.
     */
    @ManyToOne
    @JoinColumn(name = "vuelo_fk")
    @JsonBackReference
    private Vuelo vuelo;
}