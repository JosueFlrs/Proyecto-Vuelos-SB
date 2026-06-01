package SistemaVuelosSB.entities;

/**
 * Enumeración que categoriza los distintos tipos de acomodación, tarifas
 * y niveles de confort disponibles para un pasajero del sistema.
 *
 * @author Josue Flores
 */
public enum Clase {
    /** Clase ejecutiva premium con servicios exclusivos a bordo. */
    BUSINESS,

    /** Clase estándar de viaje con tarifas intermedias. */
    TURISTA,

    /** Clase económica base orientada a costos reducidos. */
    ECONOMY
}