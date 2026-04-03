package co.edu.uptcsoft.excepcion;

/**
 * Indica que el usuario envio datos inconsistentes o incompletos.
 */
public class EntradaInvalidaException extends RuntimeException {

    /**
     * Crea la excepcion con un mensaje claro para el usuario.
     *
     * @param mensaje detalle del error.
     */
    public EntradaInvalidaException(String mensaje) {
        super(mensaje);
    }
}
