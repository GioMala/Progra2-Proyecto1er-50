package co.edu.uptcsoft.excepcion;

/**
 * Indica que una entidad buscada no existe en el sistema.
 */
public class RecursoNoEncontradoException extends RuntimeException {

    /**
     * Crea la excepcion con el detalle del recurso faltante.
     *
     * @param mensaje descripcion del error.
     */
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
