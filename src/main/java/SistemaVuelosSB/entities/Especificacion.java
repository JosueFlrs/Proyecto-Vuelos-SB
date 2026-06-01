package SistemaVuelosSB.entities;

/**
 * Interfaz de dominio técnico que prescribe la obligatoriedad de declarar
 * características de ingeniería de los vehículos aéreos de la flota.
 *
 * @author Josue Flores
 */
public interface Especificacion {

    /**
     * Provee el modelo identificador de la planta motriz de la aeronave.
     *
     * @return Tipo de turbina configurada.
     */
    public String tipoTurbina();

    /**
     * Provee el modelo comercial o de ingeniería de la aeronave.
     *
     * @return Nombre de fabricante o tipo de avión.
     */
    public String tipoAvion();
}