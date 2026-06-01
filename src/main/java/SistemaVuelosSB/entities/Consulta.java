package SistemaVuelosSB.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

/**
 * Entidad de persistencia orientada a trackear y auditar las operaciones de búsqueda
 * o consultas informativas de vuelos efectuadas por los usuarios.
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "consulta")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Consulta extends Base{

    /** Número consecutivo o código identificador del ticket de consulta. */
    @Column(name = "consulta_numero")
    private int numeroConsulta;

    /** Relación uno a uno que apunta directamente al {@link Vuelo} objeto de la consulta. */
    @OneToOne
    @JoinColumn(name = "vuelo_fk")
    private Vuelo vuelo;
}