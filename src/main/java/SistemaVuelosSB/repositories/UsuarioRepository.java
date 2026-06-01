package SistemaVuelosSB.repositories;

import SistemaVuelosSB.entities.Usuario;

/**
 * Repositorio JPA especializado para la gestión de persistencia de entidades {@link Usuario}.
 * <p>
 * Encargado de canalizar el acceso y control de datos de las cuentas y perfiles de clientes.
 * </p>
 *
 * @author Josue Flores
 */
public interface UsuarioRepository extends BaseRepository<Usuario, Long>{
}