package co.edu.uptcsoft.modelo;

/**
 * Representa un medico cargado desde el archivo JSON institucional.
 */
public class Medico {

    /** Identificador interno del medico. */
    private String id;

    /** Nombre completo del medico. */
    private String nombreCompleto;

    /** Documento de identidad. */
    private String documento;

    /** Registro medico profesional. */
    private String registroMedico;

    /** Especialidad del medico. */
    private String especialidad;

    /** Correo de contacto. */
    private String correo;

    /** Telefono de contacto. */
    private String telefono;

    /**
     * Constructor vacio requerido por JSON.
     */
    public Medico() {
    }

    /**
     * Obtiene el id del medico.
     *
     * @return id del medico.
     */
    public String getId() {
        return id;
    }

    /**
     * Actualiza el id del medico.
     *
     * @param id nuevo id.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre completo.
     *
     * @return nombre del medico.
     */
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * Actualiza el nombre del medico.
     *
     * @param nombreCompleto nuevo nombre.
     */
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    /**
     * Obtiene el documento del medico.
     *
     * @return documento del medico.
     */
    public String getDocumento() {
        return documento;
    }

    /**
     * Actualiza el documento del medico.
     *
     * @param documento nuevo documento.
     */
    public void setDocumento(String documento) {
        this.documento = documento;
    }

    /**
     * Obtiene el registro medico.
     *
     * @return registro profesional.
     */
    public String getRegistroMedico() {
        return registroMedico;
    }

    /**
     * Actualiza el registro medico.
     *
     * @param registroMedico nuevo registro.
     */
    public void setRegistroMedico(String registroMedico) {
        this.registroMedico = registroMedico;
    }

    /**
     * Obtiene la especialidad.
     *
     * @return especialidad del medico.
     */
    public String getEspecialidad() {
        return especialidad;
    }

    /**
     * Actualiza la especialidad.
     *
     * @param especialidad nueva especialidad.
     */
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    /**
     * Obtiene el correo.
     *
     * @return correo del medico.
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
     * Obtiene el telefono.
     *
     * @return telefono del medico.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Actualiza el telefono.
     *
     * @param telefono nuevo telefono.
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
