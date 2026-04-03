package co.edu.uptcsoft.modelo;

/**
 * Representa a un paciente que solicita una autorizacion.
 */
public class Paciente {

    /** Identificador unico del paciente. */
    private String id;

    /** Nombre completo del paciente. */
    private String nombreCompleto;

    /** Numero de documento del paciente. */
    private String documento;

    /** Nombre de la entidad promotora de salud. */
    private String eps;

    /**
     * Constructor vacio requerido por la persistencia JSON.
     */
    public Paciente() {
    }

    /**
     * Crea un paciente con sus datos principales.
     *
     * @param id identificador interno.
     * @param nombreCompleto nombre del paciente.
     * @param documento documento de identidad.
     * @param eps entidad de salud.
     */
    public Paciente(String id, String nombreCompleto, String documento, String eps) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.documento = documento;
        this.eps = eps;
    }

    /**
     * Obtiene el identificador interno.
     *
     * @return id del paciente.
     */
    public String getId() {
        return id;
    }

    /**
     * Actualiza el identificador interno.
     *
     * @param id nuevo id.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre completo.
     *
     * @return nombre del paciente.
     */
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * Actualiza el nombre completo.
     *
     * @param nombreCompleto nuevo nombre.
     */
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    /**
     * Obtiene el documento.
     *
     * @return documento del paciente.
     */
    public String getDocumento() {
        return documento;
    }

    /**
     * Actualiza el documento.
     *
     * @param documento nuevo documento.
     */
    public void setDocumento(String documento) {
        this.documento = documento;
    }

    /**
     * Obtiene la EPS asociada.
     *
     * @return nombre de la EPS.
     */
    public String getEps() {
        return eps;
    }

    /**
     * Actualiza la EPS asociada.
     *
     * @param eps nueva EPS.
     */
    public void setEps(String eps) {
        this.eps = eps;
    }
}
