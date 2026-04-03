package co.edu.uptcsoft.excepcion;

/**
 * Representa fallas al leer o escribir archivos JSON.
 */
public class PersistenciaException extends RuntimeException {

    /**
     * Crea la excepcion con mensaje y causa original.
     *
     * @param mensaje descripcion del problema.
     * @param causa error tecnico original.
     */
    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
