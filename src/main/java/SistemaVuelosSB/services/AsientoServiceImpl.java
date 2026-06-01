package SistemaVuelosSB.services;

import SistemaVuelosSB.entities.Aerolinea;
import SistemaVuelosSB.entities.Asiento;
import SistemaVuelosSB.repositories.AsientoRepository;
import SistemaVuelosSB.repositories.BaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementación concreta del servicio de negocio para la gestión de asientos.
 * <p>
 * Proporciona el soporte operativo heredando la funcionalidad básica CRUD de
 * {@link BaseServiceImpl} y conectando con el repositorio especializado.
 * </p>
 * * @author Josue Flores
 */
@Service
public class AsientoServiceImpl extends BaseServiceImpl<Asiento, Long> implements AsientoService {

    @Autowired
    private AsientoRepository asientoRepository;

    /**
     * Constructor principal para la inyección de dependencias del servicio de asientos.
     *
     * @param baseRepository    Instancia genérica del repositorio estructural base.
     * @param asientoRepository Instancia específica del repositorio de asientos.
     */
    public AsientoServiceImpl(BaseRepository<Asiento, Long> baseRepository, AsientoRepository asientoRepository) {
        super(baseRepository);
        this.asientoRepository = asientoRepository;
    }
}