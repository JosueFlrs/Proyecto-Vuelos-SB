package SistemaVuelosSB.config;

import SistemaVuelosSB.entities.audit.Revision;
import org.hibernate.envers.RevisionListener;

/**
 * Interceptor personalizado de Hibernate Envers encargado de manejar la creación
 * de nuevas revisiones de auditoría en el sistema.
 * * @author Josue Flores
 */
public class CustomRevisionListener implements RevisionListener {

    /**
     * Se invoca automáticamente cuando una nueva entidad de revisión va a ser persistida.
     * Permite inyectar datos personalizados en el historial de auditoría (ej. usuario actual).
     *
     * @param revisionEntity La entidad genérica que representa la revisión actual.
     */
    @Override
    public void newRevision(Object revisionEntity) {
        final Revision revision = (Revision) revisionEntity;
    }
}