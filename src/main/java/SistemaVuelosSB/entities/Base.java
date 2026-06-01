package SistemaVuelosSB.entities;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * Superclase de mapeo estructural (MappedSuperclass) utilizada como pauta fundamental
 * para proveer la clave primaria e identidad única a todas las entidades del dominio.
 * <p>
 * Implementa {@link Serializable} para facilitar los mecanismos de transporte y cachés.
 * </p>
 *
 * @author Josue Flores
 */
@MappedSuperclass
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Base implements Serializable {

    /** Identificador numérico único autogenerado bajo estrategia de identidad para la persistencia. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}