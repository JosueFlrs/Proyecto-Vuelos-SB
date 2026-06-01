package SistemaVuelosSB.services;

import SistemaVuelosSB.entities.Vuelo;
import SistemaVuelosSB.repositories.BaseRepository;
import SistemaVuelosSB.repositories.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación del servicio de negocio encargado del control operacional y
 * de la ejecución de queries personalizadas de vuelos.
 * * @author Josue Flores
 */
@Service
public class VueloServiceImpl extends BaseServiceImpl<Vuelo, Long> implements VueloService {

    @Autowired
    private VueloRepository vueloRepository;

    /**
     * Constructor principal de inyección de dependencias para la gestión de vuelos.
     *
     * @param baseRepository  Instancia del repositorio genérico estructurado.
     * @param vueloRepository Instancia del repositorio JPA especializado de vuelos.
     */
    public VueloServiceImpl(BaseRepository<Vuelo, Long> baseRepository, VueloRepository vueloRepository) {
        super(baseRepository);
        this.vueloRepository = vueloRepository;
    }

    /**
     * Busca vuelos delegando la ejecución del filtrado al repositorio de persistencia.
     *
     * @param filtro Criterio enviado para matchear con los registros de vuelos.
     * @return Listado de vuelos encontrados.
     * @throws Exception Si ocurre un fallo en la base de datos.
     */
    @Override
    public List<Vuelo> search(String filtro) throws Exception {
        try {
            List<Vuelo> vuelos = vueloRepository.search(filtro);
            return vuelos;
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
}