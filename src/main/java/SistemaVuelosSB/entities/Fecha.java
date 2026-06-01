package SistemaVuelosSB.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

import java.util.Date;

/**
 * Entidad de persistencia encargada de normalizar y envolver los componentes cronológicos
 * y calendarios operativos asociados a las salidas de los vuelos.
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "fecha")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Fecha extends Base{

    /** Valor de tipo fecha de base de datos sin componente de tiempo estricto. */
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
}