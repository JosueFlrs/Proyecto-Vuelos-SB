package SistemaVuelosSB.services;

import SistemaVuelosSB.entities.Aerolinea;
import SistemaVuelosSB.entities.Persona;
import SistemaVuelosSB.repositories.BaseRepository;
import SistemaVuelosSB.repositories.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementación del servicio encargado de procesar las acciones y reglas de negocio
 * globales aplicadas sobre la información de las personas registradas.
 * * @author Josue Flores
 */
@Service
public class PersonaServiceImpl extends BaseServiceImpl<Persona, Long> implements PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    /**
     * Constructor principal de dependencias para el servicio de personas.
     *
     * @param baseRepository    Instancia genérica del repositorio estructural base.
     * @param personaRepository Instancia de repositorio JPA para la entidad Persona.
     */
    public PersonaServiceImpl(BaseRepository<Persona, Long> baseRepository, PersonaRepository personaRepository) {
        super(baseRepository);
        this.personaRepository = personaRepository;
    }
}