package co.edu.uptcsoft.modelo;

import co.edu.uptcsoft.enums.EstadoAutorizacion;

import java.time.LocalDate;

/**
 * Representa una autorizacion medica solicitada por un paciente.
 */
public class Autorizacion {

    /** Identificador unico de la autorizacion. */
    private String id;

    /** Datos del paciente solicitante. */
    private Paciente paciente;

    /** Nombre del procedimiento o servicio solicitado. */
    private String procedimiento;

    /** Fecha en la que se registra la solicitud. */
    private LocalDate fechaSolicitud;

    /** Estado actual del tramite. */
    private EstadoAutorizacion estado;

    /** Identificador de la secretaria responsable. */
    private String idSecretariaAsignada;

    /** Observaciones del seguimiento. */
    private String observacion;

    /**
     * Constructor vacio requerido por JSON.
     */
    public Autorizacion() {
    }

    /**
     * Crea una autorizacion con los datos esenciales.
     *
     * @param id identificador unico.
     * @param paciente paciente solicitante.
     * @param procedimiento servicio solicitado.
     * @param fechaSolicitud fecha de registro.
     * @param estado estado inicial.
     * @param idSecretariaAsignada secretaria responsable.
     * @param observacion detalle de seguimiento.
     */
    public Autorizacion(String id, Paciente paciente, String procedimiento, LocalDate fechaSolicitud,
                        EstadoAutorizacion estado, String idSecretariaAsignada, String observacion) {
        this.id = id;
        this.paciente = paciente;
        this.procedimiento = procedimiento;
        this.fechaSolicitud = fechaSolicitud;
        this.estado = estado;
        this.idSecretariaAsignada = idSecretariaAsignada;
        this.observacion = observacion;
    }

    /**
     * Obtiene el identificador.
     *
     * @return id de la autorizacion.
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
     * Obtiene el paciente asociado.
     *
     * @return paciente de la solicitud.
     */
    public Paciente getPaciente() {
        return paciente;
    }

    /**
     * Actualiza el paciente asociado.
     *
     * @param paciente nuevo paciente.
     */
    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    /**
     * Obtiene el procedimiento solicitado.
     *
     * @return procedimiento medico.
     */
    public String getProcedimiento() {
        return procedimiento;
    }

    /**
     * Actualiza el procedimiento solicitado.
     *
     * @param procedimiento nuevo procedimiento.
     */
    public void setProcedimiento(String procedimiento) {
        this.procedimiento = procedimiento;
    }

    /**
     * Obtiene la fecha de solicitud.
     *
     * @return fecha de registro.
     */
    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    /**
     * Actualiza la fecha de solicitud.
     *
     * @param fechaSolicitud nueva fecha.
     */
    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    /**
     * Obtiene el estado actual.
     *
     * @return estado del tramite.
     */
    public EstadoAutorizacion getEstado() {
        return estado;
    }

    /**
     * Actualiza el estado del tramite.
     *
     * @param estado nuevo estado.
     */
    public void setEstado(EstadoAutorizacion estado) {
        this.estado = estado;
    }

    /**
     * Obtiene la secretaria asignada.
     *
     * @return id de la secretaria responsable.
     */
    public String getIdSecretariaAsignada() {
        return idSecretariaAsignada;
    }

    /**
     * Actualiza la secretaria asignada.
     *
     * @param idSecretariaAsignada nuevo id de secretaria.
     */
    public void setIdSecretariaAsignada(String idSecretariaAsignada) {
        this.idSecretariaAsignada = idSecretariaAsignada;
    }

    /**
     * Obtiene la observacion del tramite.
     *
     * @return observacion registrada.
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     * Actualiza la observacion del tramite.
     *
     * @param observacion nuevo comentario.
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}
