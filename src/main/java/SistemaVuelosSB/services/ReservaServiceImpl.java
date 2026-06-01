package SistemaVuelosSB.services;

import SistemaVuelosSB.dto.ReservaDTO;
import SistemaVuelosSB.entities.Reserva;
import SistemaVuelosSB.entities.Tarjeta;
import SistemaVuelosSB.entities.Usuario;
import SistemaVuelosSB.entities.Vuelo;
import SistemaVuelosSB.repositories.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementación del servicio de reservas que se encarga de la lógica transaccional
 * compleja para coordinar la creación de una reserva.
 * <p>
 * Vincula de manera relacional el vuelo seleccionado, los datos del usuario
 * y la información del método de pago.
 * </p>
 * * @author Josue Flores
 */
@Service
public class ReservaServiceImpl extends BaseServiceImpl<Reserva, Long> implements ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private VueloRepository vueloRepository;
    @Autowired
    private TarjetaRepository tarjetaRepository;

    /**
     * Constructor principal del servicio de reservas que inyecta su respectivo repositorio.
     *
     * @param baseRepository    Instancia genérica estructural.
     * @param reservaRepository Instancia del repositorio JPA para reservas.
     */
    public ReservaServiceImpl(BaseRepository<Reserva, Long> baseRepository, ReservaRepository reservaRepository) {
        super(baseRepository);
        this.reservaRepository = reservaRepository;
    }

    /**
     * Registra una reserva en el sistema de manera transaccional integral.
     * <p>
     * Obtiene el vuelo, genera la reserva física, almacena el método de pago
     * y crea un nuevo usuario vinculado a todo el flujo operativo.
     * </p>
     *
     * @param dto Estructura con la información consolidada enviada por el cliente.
     * @return La entidad de la {@link Reserva} guardada.
     * @throws Exception Si el ID del vuelo no existe o se genera un fallo de persistencia.
     */
    @Override
    @Transactional
    public Reserva crearReserva(ReservaDTO dto) throws Exception {
        try {
            Vuelo vuelo = vueloRepository.findById(dto.getVueloId()).orElseThrow();

            Reserva reserva = new Reserva();
            reserva.setVueloReservado(vuelo);
            reserva = reservaRepository.save(reserva);

            Tarjeta tarjeta = new Tarjeta();
            tarjeta.setNumeroTarjeta(dto.getNumeroTarjeta());
            tarjeta.setTipoTarjeta(dto.getTipoTarjeta());
            tarjetaRepository.save(tarjeta);

            Usuario usuario = new Usuario();
            usuario.setNombrePersona(dto.getNombre());
            usuario.setApellidoPersona(dto.getApellido());
            usuario.setDniPersona(dto.getDni());
            usuario.setCorreoElectronicoUsuario(dto.getCorreoElectronico());
            usuario.addTarjeta(tarjeta);

            usuario.setReserva(reserva);
            usuario = usuarioRepository.save(usuario);

            return reserva;
        }catch (Exception e){
            throw new Exception(e.getMessage());
        }
    }
}