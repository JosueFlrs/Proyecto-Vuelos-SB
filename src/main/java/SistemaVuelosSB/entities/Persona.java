package SistemaVuelosSB.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

/**
 * Entidad de persistencia que modela la estructura base para los datos de identidad
 * de cualquier individuo en el sistema.
 * <p>
 * Define una estrategia de herencia de tabla unida (InheritanceType.JOINED), actuando
 * como clase madre para entidades más específicas como pilotos o usuarios.
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "persona")
@Inheritance(strategy = InheritanceType.JOINED)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Persona extends Base{

    /** Documento Nacional de Identidad de la persona. */
    @Column(name = "persona_dni")
    protected int dniPersona;

    /** Nombre o nombres de pila de la persona. */
    @Column(name = "persona_nombre")
    protected String nombrePersona;

    /** Apellido o apellidos de la persona. */
    @Column(name = "persona_apellido")
    protected String apellidoPersona;
}