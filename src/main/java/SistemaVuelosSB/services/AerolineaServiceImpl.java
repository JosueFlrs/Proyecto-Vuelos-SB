package SistemaVuelosSB.services;

import SistemaVuelosSB.entities.Aerolinea;
import SistemaVuelosSB.repositories.AerolineaRepository;
import SistemaVuelosSB.repositories.BaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación concreta del servicio de negocio encargado de procesar
 * el comportamiento y peticiones de las aerolíneas del sistema.
 * <p>
 * Extiende de {@link BaseServiceImpl} heredando la automatización CRUD.
 * </p>
 * * @author Josue Flores
 */
@Service
public class AerolineaServiceImpl extends BaseServiceImpl<Aerolinea, Long> implements AerolineaService {

    @Autowired
    private AerolineaRepository aerolineaRepository;

    /**
     * Constructor principal de inyección de dependencias para el servicio de aerolíneas.
     *
     * @param baseRepository      Instancia genérica del repositorio base.
     * @param aerolineaRepository Instancia específica del repositorio de aerolíneas.
     */
    public AerolineaServiceImpl(BaseRepository<Aerolinea, Long> baseRepository, AerolineaRepository aerolineaRepository) {
        super(baseRepository);
        this.aerolineaRepository = aerolineaRepository;
    }
}