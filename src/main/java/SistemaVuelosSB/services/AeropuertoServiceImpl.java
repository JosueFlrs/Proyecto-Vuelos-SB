package SistemaVuelosSB.services;

import SistemaVuelosSB.entities.Aerolinea;
import SistemaVuelosSB.entities.Aeropuerto;
import SistemaVuelosSB.repositories.AeropuertoRepository;
import SistemaVuelosSB.repositories.BaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementación de la capa de servicios dedicada a resolver la lógica
 * operacional de los aeropuertos registrados.
 * * @author Josue Flores
 */
@Service
public class AeropuertoServiceImpl extends BaseServiceImpl<Aeropuerto, Long> implements AeropuertoService {

    @Autowired
    private AeropuertoRepository aeropuertoRepository;

    /**
     * Constructor de inyección para inicializar repositorios de gestión de aeropuertos.
     *
     * @param baseRepository       Instancia genérica del repositorio estructural base.
     * @param aeropuertoRepository Instancia de repositorio JPA para aeropuertos.
     */
    public AeropuertoServiceImpl(BaseRepository<Aeropuerto, Long> baseRepository, AeropuertoRepository aeropuertoRepository) {
        super(baseRepository);
        this.aeropuertoRepository = aeropuertoRepository;
    }
}