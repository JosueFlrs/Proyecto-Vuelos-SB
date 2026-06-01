package SistemaVuelosSB.entities;

/**
 * Enumeración encargada de segmentar las modalidades admisibles de instrumentos
 * financieros basados en plásticos bancarios.
 *
 * @author Josue Flores
 */
public enum TipoTarjeta {
    /** Tarjeta vinculada directamente a los fondos de la cuenta corriente o de ahorros. */
    DEBITO,

    /** Tarjeta vinculada a una línea de crédito de financiamiento otorgada por una entidad bancaria. */
    CREDITO
}