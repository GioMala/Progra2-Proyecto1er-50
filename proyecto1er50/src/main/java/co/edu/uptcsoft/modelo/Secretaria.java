package co.edu.uptcsoft.modelo;

/**
 * Representa a una secretaria encargada de gestionar autorizaciones.
 */
public class Secretaria {

    /** Identificador unico de la secretaria. */
    private String id;

    /** Nombre completo de la secretaria. */
    private String nombreCompleto;

    /** Correo de contacto institucional. */
    private String correo;

    /** Area o especialidad de apoyo. */
    private String area;

    /**
     * Constructor vacio requerido por JSON.
     */
    public Secretaria() {
    }

    /**
     * Crea una secretaria con sus datos basicos.
     *
     * @param id identificador unico.
     * @param nombreCompleto nombre completo.
     * @param correo correo de contacto.
     * @param area area de trabajo.
     */
    public Secretaria(String id, String nombreCompleto, String correo, String area) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.area = area;
    }

    /**
     * Obtiene el identificador.
     *
     * @return id de la secretaria.
     */
    public String getId() {
        return id;
    }

    /**
     * Actualiza el identificador.
     *
     * @param id nuevo id.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre completo.
     *
     * @return nombre de la secretaria.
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
     * Obtiene el correo.
     *
     * @return correo institucional.
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Actualiza el correo.
     *
     * @param correo nuevo correo.
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Obtiene el area asignada.
     *
     * @return area de trabajo.
     */
    public String getArea() {
        return area;
    }

    /**
     * Actualiza el area asignada.
     *
     * @param area nueva area.
     */
    public void setArea(String area) {
        this.area = area;
    }
}
