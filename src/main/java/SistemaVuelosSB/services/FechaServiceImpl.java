package SistemaVuelosSB.services;

import SistemaVuelosSB.entities.Aerolinea;
import SistemaVuelosSB.entities.Fecha;
import SistemaVuelosSB.repositories.BaseRepository;
import SistemaVuelosSB.repositories.FechaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementación concreta del servicio encargado del control operativo
 * de los registros de fechas de vuelos.
 * * @author Josue Flores
 */
@Service
public class FechaServiceImpl extends BaseServiceImpl<Fecha, Long> implements FechaService {

    @Autowired
    private FechaRepository fechaRepository;

    /**
     * Constructor que enlaza los repositorios base y específicos del control de fechas.
     *
     * @param baseRepository  Instancia genérica del repositorio base estructural.
     * @param fechaRepository Instancia del repositorio JPA asignado para fechas.
     */
    public FechaServiceImpl(BaseRepository<Fecha, Long> baseRepository, FechaRepository fechaRepository) {
        super(baseRepository);
        this.fechaRepository = fechaRepository;
    }
}