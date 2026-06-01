package SistemaVuelosSB.services;

import SistemaVuelosSB.entities.Aerolinea;
import SistemaVuelosSB.entities.Avion;
import SistemaVuelosSB.repositories.AvionRepository;
import SistemaVuelosSB.repositories.BaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementación del servicio de negocio encargado de procesar la lógica
 * operacional de la flota de aviones en el sistema.
 * * @author Josue Flores
 */
@Service
public class AvionServiceImpl extends BaseServiceImpl<Avion, Long> implements AvionService {

    @Autowired
    private AvionRepository avionRepository;

    /**
     * Constructor para inicializar el servicio de aviones con sus respectivos repositorios.
     *
     * @param baseRepository  Instancia genérica del repositorio estructural base.
     * @param avionRepository Instancia específica del repositorio JPA para aviones.
     */
    public AvionServiceImpl(BaseRepository<Avion, Long> baseRepository, AvionRepository avionRepository) {
        super(baseRepository);
        this.avionRepository = avionRepository;
    }
}