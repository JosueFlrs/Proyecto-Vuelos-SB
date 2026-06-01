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
 * Entidad de persistencia que modela la estructura de datos relacional para las compañías de transporte.
 * <p>
 * Mapea directamente contra la tabla "aerolinea" e implementa el soporte de auditoría
 * de cambios por medio de la anotación {@link Audited} de Hibernate Envers.
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "aerolinea")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Aerolinea extends Base{

    /** Nombre comercial identificatorio de la aerolínea. */
    @Column(name = "aerolinea_nombre")
    private String nombreAerolinea;
}