package SistemaVuelosSB.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

/**
 * Entidad de persistencia que modela la liquidación financiera efectuada por medios plásticos o electrónicos.
 * <p>
 * Extiende la clase estructural madre {@link Pago} utilizando una clave primaria unida bajo la columna "tarjeta_id".
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "tarjeta")
@PrimaryKeyJoinColumn(name = "tarjeta_id")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Tarjeta extends Pago{

    /** Número de la tarjeta de crédito o débito utilizada. */
    @Column(name = "tarjeta_numero")
    private String numeroTarjeta;

    /** Franquicia o tipo de instrumento de pago financiero {@link TipoTarjeta}. */
    @Column(name = "tarjeta_tipo")
    @Enumerated(EnumType.STRING)
    private TipoTarjeta tipoTarjeta;
}