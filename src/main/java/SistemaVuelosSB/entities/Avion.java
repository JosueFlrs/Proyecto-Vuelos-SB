package SistemaVuelosSB.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad de persistencia que modela las aeronaves disponibles en la flota aérea del sistema.
 * <p>
 * Implementa la interfaz {@link Especificacion} para proveer detalles de manufactura y agrupa
 * una colección unidireccional de asientos mediante una relación uno a muchos.
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "avion")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Avion extends Base implements Especificacion{

    /** Código o número de matrícula interno asignado al avión. */
    @Column(name = "avion_numero")
    private int numeroAvion;

    /** Listado completo de asientos configurados y pertenecientes a la cabina del avión. */
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "avion_fk")
    private List<Asiento> asientos = new ArrayList<>();

    /**
     * Vincula y añade un asiento al listado de distribución de la aeronave.
     *
     * @param asientos Instancia del asiento a incorporar.
     */
    public void addAsiento(Asiento asientos){
        this.asientos.add(asientos);
    }

    /**
     * Remueve y desvincula un asiento del listado de distribución de la aeronave.
     *
     * @param asientos Instancia del asiento a quitar.
     */
    public void removeAsiento(Asiento asientos){
        this.asientos.remove(asientos);
    }

    /**
     * Retorna el identificador técnico o modelo de turbina instalada por defecto.
     *
     * @return Cadena de texto con el modelo de turbina.
     */
    @Override
    public String tipoTurbina() {
        return "T-567";
    }

    /**
     * Retorna la especificación del modelo comercial del fabricante de la aeronave.
     *
     * @return Cadena de texto con el modelo del avión.
     */
    @Override
    public String tipoAvion() {
        return "Boing747";
    }
}