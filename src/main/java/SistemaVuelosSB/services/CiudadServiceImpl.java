package SistemaVuelosSB.services;

import SistemaVuelosSB.entities.Aerolinea;
import SistemaVuelosSB.entities.Ciudad;
import SistemaVuelosSB.repositories.BaseRepository;
import SistemaVuelosSB.repositories.CiudadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementación de la capa de servicios encargada de orquestar el comportamiento
 * y almacenamiento de las distintas ciudades.
 * * @author Josue Flores
 */
@Service
public class CiudadServiceImpl extends BaseServiceImpl<Ciudad, Long> implements CiudadService {

    @Autowired
    private CiudadRepository ciudadRepository;

    /**
     * Constructor de inyección para inicializar la persistencia y control de ciudades.
     *
     * @param baseRepository   Instancia genérica del repositorio estructural base.
     * @param ciudadRepository Instancia del repositorio JPA específico para ciudades.
     */
    public CiudadServiceImpl(BaseRepository<Ciudad, Long> baseRepository, CiudadRepository ciudadRepository) {
        super(baseRepository);
        this.ciudadRepository = ciudadRepository;
    }
}