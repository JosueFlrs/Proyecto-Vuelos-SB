package SistemaVuelosSB.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

/**
 * Entidad de persistencia encargada de catalogar los destinos geográficos o localidades.
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "ciudad")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Ciudad extends Base{

    /** Nombre geográfico oficial de la ciudad. */
    @Column(name = "ciudad_nombre")
    private String nombreCiudad;
}