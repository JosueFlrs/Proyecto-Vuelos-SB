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
 * Entidad de persistencia que representa a los clientes u operadores registrados en la aplicación web.
 * <p>
 * Hereda las características civiles de {@link Persona} y congrega todo su historial
 * de itinerarios, búsquedas efectuadas y medios de pago guardados.
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "usuario")
@PrimaryKeyJoinColumn(name = "usuario_id")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Usuario extends Persona{

    /** Número correlativo interno del perfil de usuario. */
    @Column(name = "usuario_numero")
    private int numeroUsuario;

    /** Clave hash o contraseña de credenciales de autenticación del usuario. */
    @Column(name = "usuario_contrasenia")
    private String contraseniaUsuario;

    /** Cuenta de correo electrónico del usuario utilizada como login o contacto. */
    @Column(name = "correo_electronico_usuario")
    private String correoElectronicoUsuario;

    /** Relación muchos a uno que conecta al usuario con su reserva actual. */
    @ManyToOne
    @JoinColumn(name = "reserva_fk")
    private Reserva reserva;

    /** Listado de consultas lógicas de búsquedas de pasajes guardadas por el cliente. */
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "usuario_fk")
    private List<Consulta> consultas = new ArrayList<>();

    /** Listado de tarjetas guardadas en la billetera del cliente para agilizar transacciones. */
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "usuario_fk")
    private List<Tarjeta> tarjetas = new ArrayList<>();

    /**
     * Añade y vincula un registro de búsqueda al historial del usuario.
     *
     * @param consultas Instancia de la consulta realizada.
     */
    public void addConsulta(Consulta consultas){
        this.consultas.add(consultas);
    }

    /**
     * Desvincula y remueve una consulta del historial del usuario.
     *
     * @param consultas Instancia de la consulta a eliminar.
     */
    public void removeConsulta(Consulta consultas){
        this.consultas.remove(consultas);
    }

    /**
     * Registra un nuevo plástico financiero en la billetera digital del usuario.
     *
     * @param tarjetas Instancia de la tarjeta a enrolar.
     */
    public void addTarjeta(Tarjeta tarjetas){
        this.tarjetas.add(tarjetas);
    }

    /**
     * Remueve un plástico financiero previamente enrolado de la billetera digital del usuario.
     *
     * @param tarjetas Instancia de la tarjeta a eliminar.
     */
    public void removeTarjeta(Tarjeta tarjetas){
        this.tarjetas.remove(tarjetas);
    }
}