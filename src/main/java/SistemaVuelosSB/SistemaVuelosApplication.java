package SistemaVuelosSB;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de configuración y punto de entrada para arrancar
 * el ecosistema completo de la aplicación Spring Boot de Sistema de Vuelos.
 * * @author Josue Flores
 */
@SpringBootApplication
public class SistemaVuelosApplication {

	/**
	 * Método de inicio (Main) que arranca el servidor embebido de la aplicación.
	 *
	 * @param args Parámetros opcionales de ejecución pasados por consola.
	 */
	public static void main(String[] args) {
		SpringApplication.run(SistemaVuelosApplication.class, args);
	}

}