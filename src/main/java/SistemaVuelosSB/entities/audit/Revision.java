package SistemaVuelosSB.entities.audit;

import SistemaVuelosSB.config.CustomRevisionListener;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.envers.RevisionEntity;
import org.hibernate.envers.RevisionNumber;
import org.hibernate.envers.RevisionTimestamp;

import java.io.Serializable;
import java.util.Date;

/**
 * Entidad de persistencia que extiende la estructura estándar de auditoría de Hibernate Envers.
 * <p>
 * Representa la cabecera de información global para cualquier transacción o cambio capturado,
 * mapeándose en la tabla "REVISION_INFO" y gestionada mediante {@link CustomRevisionListener}.
 * </p>
 *
 * @author Josue Flores
 */
@Entity
@Table(name = "REVISION_INFO")
@RevisionEntity(CustomRevisionListener.class)
@Data
public final class Revision implements Serializable {

    /** Identificador estático único requerido por la interfaz Serializable para control de versiones del objeto. */
    private static final long serialVersionUID = 1L;

    /** Identificador único secuencial asignado automáticamente como número identificatorio de la revisión de auditoría. */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "revision_seq")
    @SequenceGenerator(name = "revision_seq", sequenceName = "rbac.seq_revision_id")
    @RevisionNumber
    private int id;

    /** Estampa temporal precisa que guarda el instante exacto en el que la transacción fue confirmada en el sistema. */
    @Column(name = "REVISION_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    @RevisionTimestamp
    private Date date;
}