package SistemaVuelosSB.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

/**
 * Entidad de persistencia que mapea las estaciones o terminales aéreas de origen y destino.
 * <p>
 * Vincula de manera unívoca la locación física y de infraestructura con una {@link Ciudad}
 * concreta del mapa de rutas.
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "aeropuerto")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Aeropuerto extends Base{

    /** Nombre oficial o denominación comercial de la estación aeroportuaria. */
    @Column(name = "aeropuerto_nombre")
    private String nombreAeropuerto;

    /** Relación uno a uno que conecta la terminal con su correspondiente localidad urbana. */
    @OneToOne
    @JoinColumn(name = "ciudad_fk")
    private Ciudad ciudad;
}