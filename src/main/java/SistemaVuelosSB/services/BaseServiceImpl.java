package SistemaVuelosSB.services;

import SistemaVuelosSB.entities.Base;
import SistemaVuelosSB.repositories.BaseRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

/**
 * Clase abstracta que implementa la interfaz {@link BaseService}, encargada de centralizar
 * de manera genérica el comportamiento de las operaciones CRUD fundamentales.
 * <p>
 * Todas las operaciones se ejecutan dentro de un contexto transaccional nativo,
 * delegando la persistencia directa a una instancia estructural de {@link BaseRepository}.
 * </p>
 * * @param <E>  Tipo de entidad que hereda de la estructura {@link Base}.
 * @param <ID> Tipo de clave primaria serializable de la entidad.
 * @author Josue Flores
 */
public abstract class BaseServiceImpl<E extends Base, ID extends Serializable> implements BaseService<E, ID> {

    /** Repositorio genérico utilizado para realizar las operaciones sobre la base de datos. */
    protected BaseRepository<E, ID> baseRepository;

    /**
     * Constructor base de la clase abstracta de servicios.
     *
     * @param baseRepository Instancia genérica del repositorio base.
     */
    public BaseServiceImpl(BaseRepository<E, ID> baseRepository) {
        this.baseRepository = baseRepository;
    }

    /**
     * Recupera todas las entidades del tipo especificado.
     *
     * @return {@link List} con el conjunto de entidades encontradas.
     * @throws Exception Si ocurre un error interno al realizar la consulta.
     */
    @Override
    @Transactional
    public List<E> findAll() throws Exception {
        try {
            List<E> entities = baseRepository.findAll();
            return entities;
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    /**
     * Recupera las entidades de manera paginada según los criterios provistos.
     *
     * @param pageable Configuración de paginación (índice, tamaño y ordenamiento).
     * @return Objeto {@link Page} conteniendo el segmento de entidades.
     * @throws Exception Si se genera un fallo en la base de datos durante la consulta paginada.
     */
    @Override
    @Transactional
    public Page<E> findAll(Pageable pageable) throws Exception{
        try {
            Page<E> entities = baseRepository.findAll(pageable);
            return entities;
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    /**
     * Obtiene una entidad única por medio de su identificador primario.
     *
     * @param id Identificador único de la entidad buscada.
     * @return Instancia de la entidad encontrada.
     * @throws Exception Si la entidad no existe en los registros.
     */
    @Override
    @Transactional
    public E findById(ID id) throws Exception {
        try {
            Optional<E> entityOptional = baseRepository.findById(id);
            return entityOptional.get();
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    /**
     * Almacena y persiste una nueva entidad en el repositorio de datos.
     *
     * @param entity Estructura de la entidad a insertar.
     * @return La instancia procesada y guardada con su identificador asignado.
     * @throws Exception Si la entidad viola restricciones de integridad o nulidad.
     */
    @Override
    @Transactional
    public E save(E entity) throws Exception {
        try {
            entity = baseRepository.save(entity);
            return  entity;
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    /**
     * Modifica los datos de una entidad previamente registrada.
     *
     * @param id     Identificador de la entidad que se desea actualizar.
     * @param entity Estructura con las nuevas propiedades modificadas.
     * @return La entidad guardada con los valores actualizados.
     * @throws Exception Si el elemento con el ID provisto no puede ser localizado.
     */
    @Override
    @Transactional
    public E update(ID id, E entity) throws Exception {
        try {
            Optional<E> entityOptional = baseRepository.findById(id);
            E entidad = entityOptional.get();
            entidad = baseRepository.save(entity);
            return entidad;
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    /**
     * Remueve un registro de la base de datos de forma permanente según su ID.
     *
     * @param id Identificador único del elemento que se va a eliminar.
     * @return true si la operación se completó exitosamente.
     * @throws Exception Si el registro no existe en el sistema o posee restricciones de integridad.
     */
    @Override
    @Transactional
    public boolean delete(ID id) throws Exception {
        try {
            if (baseRepository.existsById(id)){
                baseRepository.deleteById(id);
                return true;
            }else{
                throw new Exception();
            }
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
}