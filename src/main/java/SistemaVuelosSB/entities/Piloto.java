package SistemaVuelosSB.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

/**
 * Entidad de persistencia que representa al personal técnico a cargo de la navegación aérea.
 * <p>
 * Extiende la estructura de {@link Persona} y mapea su clave primaria relacional
 * mediante la estrategia JOINED a través de la columna "piloto_id".
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "piloto")
@PrimaryKeyJoinColumn(name = "piloto_id")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Piloto extends Persona{

    /** Número de licencia o registro interno único del piloto. */
    @Column(name = "piloto_numero")
    private int numeroPiloto;
}