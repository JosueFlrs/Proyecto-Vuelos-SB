package SistemaVuelosSB.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

/**
 * Entidad de persistencia que representa una plaza física o butaca dentro de una aeronave.
 * <p>
 * Almacena la ubicación exacta mediante coordenadas de filas y letras, además de clasificar
 * el sector del mapa de cabina al que pertenece.
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "asiento")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Asiento extends Base{

    /** Número de la fila horizontal donde se localiza el asiento. */
    @Column(name = "asiento_fila")
    private int filaAsiento;

    /** Letra identificadora de la columna vertical que corresponde a la ubicación de la butaca. */
    @Column(name = "asiento_letra")
    private char letraAsiento;

    /** Tipo de clase de cabina y nivel de servicio del asiento {@link Clase}. */
    @Column(name = "asiento_clase")
    @Enumerated(EnumType.STRING)
    private Clase claseAsiento;
}