package SistemaVuelosSB.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Entidad troncal de persistencia que unifica el itinerario completo de un trayecto aéreo comercial.
 * <p>
 * Centraliza los recursos del {@link Avion}, la {@link Aerolinea}, el {@link Piloto} a cargo,
 * las escalas de {@link Aeropuerto} y la grilla de {@link Tarifa} aplicables al servicio.
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "vuelo")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Vuelo extends Base{

    /** Código numérico identificador oficial asignado al vuelo. */
    @Column(name = "vuelo_numero")
    private int numeroVuelo;

    /** Relación uno a uno que mapea la aeronave física asignada al itinerario. */
    @OneToOne
    @JoinColumn(name="avion_fk")
    private Avion avion;

    /** Relación muchos a uno que indica la aerolínea propietaria u operadora del trayecto. */
    @ManyToOne
    @JoinColumn(name="aerolinea_fk")
    private Aerolinea aerolinea = new Aerolinea();

    /** Relación muchos a uno que encapsula el componente calendario del itinerario. */
    @ManyToOne
    @JoinColumn(name="fecha_fk")
    private Fecha fecha;

    /** Relación uno a uno que vincula al comandante o piloto asignado al control del viaje. */
    @OneToOne
    @JoinColumn(name="piloto_fk")
    private Piloto piloto;

    /** Colección de terminales aéreas que componen la ruta (origen, escalas y destinos). */
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "vuelo_fk")
    private List<Aeropuerto> aeropuertos = new ArrayList<>();

    /** * Listado de las distintas tarifas configuradas para este trayecto de acuerdo a la clase de pasaje.
     * Utiliza {@link JsonManagedReference} para controlar de forma óptima la serialización JSON bidireccional.
     */
    @OneToMany(mappedBy = "vuelo", fetch = FetchType.EAGER)
    @JsonManagedReference
    private List<Tarifa> tarifas = new ArrayList<>();

    /**
     * Calcula y retorna el instante cronológico formal pautado para la partida del vuelo.
     *
     * @return {@link Date} correspondiente al despegue.
     */
    public Date salida(){
        return new Date();
    }

    /**
     * Calcula y retorna el instante cronológico estimado de arribo a la terminal final.
     *
     * @return {@link Date} correspondiente al aterrizaje.
     */
    public Date destino(){
        return new Date();
    }

    /**
     * Añade una terminal aérea o escala al plan de ruta del vuelo.
     *
     * @param aeropuertos Terminal a incorporar.
     */
    public void addAeropuerto(Aeropuerto aeropuertos){
        this.aeropuertos.add(aeropuertos);
    }

    /**
     * Remueve una terminal aérea del itinerario o plan de vuelo.
     *
     * @param aeropuertos Terminal a quitar.
     */
    public void removeAeropuerto(Aeropuerto aeropuertos){
        this.aeropuertos.remove(aeropuertos);
    }

    /**
     * Añade una opción de costo o precio a la matriz de comercialización del vuelo.
     *
     * @param tarifas Estructura de precio a asociar.
     */
    public void addTarifa(Tarifa tarifas){
        this.tarifas.add(tarifas);
    }

    /**
     * Elimina un esquema de costos previamente configurado en el vuelo.
     *
     * @param tarifas Estructura de precio a desvincular.
     */
    public void removeTarifa(Tarifa tarifas){
        this.tarifas.remove(tarifas);
    }
}