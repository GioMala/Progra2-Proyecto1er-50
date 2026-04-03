package co.edu.uptcsoft;

import co.edu.uptcsoft.vista.ConsolaAutorizaciones;

/**
 * Punto de entrada del sistema de autorizaciones medicas.
 */
public class Application {

    /**
     * Inicia la aplicacion, configura dependencias y ejecuta la consola.
     *
     * @param args argumentos de ejecucion no utilizados.
     */
    public static void main(String[] args) {
        new ConsolaAutorizaciones().iniciar();
    }
}
