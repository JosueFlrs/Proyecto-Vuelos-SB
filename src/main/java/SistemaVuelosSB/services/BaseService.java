package SistemaVuelosSB.services;

import SistemaVuelosSB.entities.Base;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.io.Serializable;
import java.util.List;

/**
 * Interfaz genérica base que define las operaciones primitivas del ciclo CRUD
 * para todas las capas de servicios de negocio del sistema.
 *
 * @param <E>  Tipo de entidad que extiende de {@link Base}.
 * @param <ID> Tipo de dato del identificador clave primaria de la entidad (Serializable).
 * @author Josue Flores
 */
public interface BaseService<E extends Base, ID extends Serializable>{

    /**
     * Recupera una lista completa con todas las entidades almacenadas.
     *
     * @return {@link List} que contiene todas las entidades del tipo E.
     * @throws Exception Si ocurre un problema de comunicación con la capa de datos.
     */
    public List<E> findAll() throws Exception;

    /**
     * Busca y obtiene una entidad específica según su identificador único.
     *
     * @param id El identificador único del elemento.
     * @return La entidad encontrada del tipo E.
     * @throws Exception Si la entidad no existe o hay fallos en el repositorio.
     */
    public E findById(ID id) throws Exception;

    /**
     * Guarda y persiste una nueva entidad en el sistema.
     *
     * @param entity La estructura de la entidad a almacenar.
     * @return La instancia de la entidad guardada, incluyendo su ID generado.
     * @throws Exception Si las reglas de negocio o restricciones fallan al guardar.
     */
    public E save(E entity) throws Exception;

    /**
     * Actualiza los datos de una entidad existente basada en su identificador.
     *
     * @param id     El identificador del registro a modificar.
     * @param entity La estructura de datos con los nuevos valores.
     * @return La entidad modificada y actualizada en la base de datos.
     * @throws Exception Si el id no coincide o la entidad es inválida.
     */
    public E update(ID id, E entity) throws Exception;

    /**
     * Elimina de forma física o lógica una entidad del almacén mediante su identificador.
     *
     * @param id El identificador único del elemento a remover.
     * @return true si la eliminación fue exitosa, de lo contrario false.
     * @throws Exception Si el registro está enlazado a otras restricciones y no se puede borrar.
     */
    public boolean delete(ID id) throws Exception;

    /**
     * Recupera un segmento paginado de entidades acorde a la configuración de paginación.
     *
     * @param pageable Parámetro que especifica el número de página, tamaño y ordenamiento.
     * @return Un objeto {@link Page} con el subconjunto de entidades correspondientes.
     * @throws Exception Si falla la consulta paginada en el servidor.
     */
    public Page<E> findAll(Pageable pageable) throws Exception;
}