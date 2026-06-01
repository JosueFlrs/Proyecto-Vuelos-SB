package SistemaVuelosSB.services;

import SistemaVuelosSB.entities.Piloto;
import SistemaVuelosSB.repositories.BaseRepository;
import SistemaVuelosSB.repositories.PilotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementación concreta de la capa de servicios encargada de orquestar
 * las reglas de negocio y almacenamiento de los pilotos del sistema.
 * * @author Josue Flores
 */
@Service
public class PilotoServiceImpl extends BaseServiceImpl<Piloto, Long> implements PilotoService {

    @Autowired
    private PilotoRepository pilotoRepository;

    /**
     * Constructor principal para la inyección de dependencias del repositorio de pilotos.
     *
     * @param baseRepository   Instancia genérica del repositorio base estructural.
     * @param pilotoRepository Instancia específica del repositorio JPA asignado a pilotos.
     */
    public PilotoServiceImpl(BaseRepository<Piloto, Long> baseRepository, PilotoRepository pilotoRepository) {
        super(baseRepository);
        this.pilotoRepository = pilotoRepository;
    }
}