package co.edu.uptcsoft.controlador;

import co.edu.uptcsoft.enums.EstadoAutorizacion;
import co.edu.uptcsoft.modelo.Autorizacion;
import co.edu.uptcsoft.modelo.Cup;
import co.edu.uptcsoft.modelo.Medico;
import co.edu.uptcsoft.modelo.Paciente;
import co.edu.uptcsoft.modelo.Secretaria;
import co.edu.uptcsoft.persistencia.RepositorioAutorizacionJson;
import co.edu.uptcsoft.persistencia.RepositorioCupJson;
import co.edu.uptcsoft.persistencia.RepositorioMedicoJson;
import co.edu.uptcsoft.persistencia.RepositorioSecretariaJson;
import co.edu.uptcsoft.servicio.ServicioAutorizacion;
import co.edu.uptcsoft.servicio.ServicioCup;
import co.edu.uptcsoft.servicio.ServicioMedico;
import co.edu.uptcsoft.servicio.ServicioReportes;
import co.edu.uptcsoft.servicio.ServicioSecretaria;

import java.nio.file.Path;
import java.util.List;

/**
 * Coordina la comunicacion entre la vista y la capa de servicios.
 */
public class ControladorAutorizaciones {

    /** Servicio principal de autorizaciones. */
    private final ServicioAutorizacion servicioAutorizacion;

    /** Servicio encargado de la gestion de secretarias. */
    private final ServicioSecretaria servicioSecretaria;

    /** Servicio que genera reportes del sistema. */
    private final ServicioReportes servicioReportes;

    /** Servicio de consulta de medicos. */
    private final ServicioMedico servicioMedico;

    /** Servicio de consulta del catalogo CUPS. */
    private final ServicioCup servicioCup;

    /**
     * Crea el controlador con sus servicios asociados.
     *
     * @param servicioAutorizacion servicio de autorizaciones.
     * @param servicioSecretaria servicio de secretarias.
     * @param servicioReportes servicio de reportes.
     * @param servicioMedico servicio de medicos.
     * @param servicioCup servicio de catalogo CUPS.
     */
    public ControladorAutorizaciones(ServicioAutorizacion servicioAutorizacion,
                                     ServicioSecretaria servicioSecretaria,
                                     ServicioReportes servicioReportes,
                                     ServicioMedico servicioMedico,
                                     ServicioCup servicioCup) {
        this.servicioAutorizacion = servicioAutorizacion;
        this.servicioSecretaria = servicioSecretaria;
        this.servicioReportes = servicioReportes;
        this.servicioMedico = servicioMedico;
        this.servicioCup = servicioCup;
    }

    /**
     * Construye un controlador con la configuracion por defecto del proyecto.
     *
     * @param directorioDatos carpeta donde se almacenan los archivos JSON.
     * @return controlador listo para usar.
     */
    public static ControladorAutorizaciones crearPredeterminado(Path directorioDatos) {
        RepositorioSecretariaJson repositorioSecretaria = new RepositorioSecretariaJson(
                directorioDatos.resolve("secretarias.json"));
        RepositorioAutorizacionJson repositorioAutorizacion = new RepositorioAutorizacionJson(
                directorioDatos.resolve("autorizaciones.json"));
        RepositorioMedicoJson repositorioMedico = new RepositorioMedicoJson(
                directorioDatos.resolve("medicos.json"));
        RepositorioCupJson repositorioCup = new RepositorioCupJson(
                directorioDatos.resolve("cups.json"));

        ServicioSecretaria servicioSecretaria = new ServicioSecretaria(repositorioSecretaria);
        ServicioAutorizacion servicioAutorizacion = new ServicioAutorizacion(
                repositorioAutorizacion, repositorioSecretaria);
        ServicioMedico servicioMedico = new ServicioMedico(repositorioMedico);
        ServicioCup servicioCup = new ServicioCup(repositorioCup);
        ServicioReportes servicioReportes = new ServicioReportes(servicioAutorizacion, servicioSecretaria);

        return new ControladorAutorizaciones(
                servicioAutorizacion, servicioSecretaria, servicioReportes, servicioMedico, servicioCup);
    }

    /**
     * Registra una autorizacion nueva.
     *
     * @param paciente paciente solicitante.
     * @param procedimiento procedimiento requerido.
     * @param idSecretaria secretaria responsable.
     * @param observacion observacion inicial.
     * @return autorizacion creada.
     */
    public Autorizacion registrarAutorizacion(Paciente paciente, String procedimiento,
                                              String idSecretaria, String observacion) {
        return servicioAutorizacion.registrarAutorizacion(paciente, procedimiento, idSecretaria, observacion);
    }

    /**
     * Devuelve todas las autorizaciones registradas.
     *
     * @return lista de autorizaciones.
     */
    public List<Autorizacion> listarAutorizaciones() {
        return servicioAutorizacion.listarAutorizaciones();
    }

    /**
     * Reasigna una autorizacion a una secretaria.
     *
     * @param idAutorizacion autorizacion a modificar.
     * @param idSecretaria nueva secretaria responsable.
     */
    public void asignarAutorizacion(String idAutorizacion, String idSecretaria) {
        servicioAutorizacion.asignarSecretaria(idAutorizacion, idSecretaria);
    }

    /**
     * Actualiza el estado de una autorizacion.
     *
     * @param idAutorizacion autorizacion a modificar.
     * @param estado nuevo estado.
     * @param observacion observacion de seguimiento.
     */
    public void actualizarEstado(String idAutorizacion, EstadoAutorizacion estado, String observacion) {
        servicioAutorizacion.actualizarEstado(idAutorizacion, estado, observacion);
    }

    /**
     * Retorna el reporte general del sistema.
     *
     * @return reporte en formato texto.
     */
    public String generarReporte() {
        return servicioReportes.generarReporteGeneral();
    }

    /**
     * Lista las secretarias disponibles.
     *
     * @return secretarias registradas.
     */
    public List<Secretaria> listarSecretarias() {
        return servicioSecretaria.listarSecretarias();
    }

    /**
     * Lista los medicos disponibles en el sistema.
     *
     * @return medicos cargados desde el archivo JSON.
     */
    public List<Medico> listarMedicos() {
        return servicioMedico.listarMedicos();
    }

    /**
     * Busca medicos por nombre o especialidad.
     *
     * @param criterio texto de busqueda.
     * @return medicos encontrados.
     */
    public List<Medico> buscarMedicos(String criterio) {
        return servicioMedico.buscarPorNombreOEspecialidad(criterio);
    }

    /**
     * Busca registros CUPS por codigo o nombre.
     *
     * @param criterio texto de busqueda.
     * @return registros encontrados.
     */
    public List<Cup> buscarCups(String criterio) {
        return servicioCup.buscarPorNombreOCodigo(criterio);
    }

    /**
     * Lista registros iniciales del catalogo CUPS.
     *
     * @return primeros registros del catalogo.
     */
    public List<Cup> listarPrimerosCups() {
        return servicioCup.listarPrimerosRegistros();
    }

    /**
     * Carga informacion de ejemplo cuando los archivos estan vacios.
     */
    public void cargarDatosInicialesSiEsNecesario() {
        if (servicioSecretaria.listarSecretarias().isEmpty()) {
            servicioSecretaria.registrarSecretaria(
                    new Secretaria("SEC-01", "Laura Gomez", "laura.gomez@clinica.com", "Imagenologia"));
            servicioSecretaria.registrarSecretaria(
                    new Secretaria("SEC-02", "Paula Rojas", "paula.rojas@clinica.com", "Cirugia"));
        }

        if (servicioAutorizacion.listarAutorizaciones().isEmpty()) {
            Autorizacion primera = servicioAutorizacion.registrarAutorizacion(
                    new Paciente("PAC-01", "Carlos Perez", "10101010", "Salud Total"),
                    "Resonancia magnetica",
                    "SEC-01",
                    "Solicitud prioritaria por dolor persistente."
            );
            servicioAutorizacion.registrarAutorizacion(
                    new Paciente("PAC-02", "Mariana Lopez", "20202020", "Nueva EPS"),
                    "Valoracion prequirurgica",
                    "SEC-02",
                    "Pendiente soportes del especialista."
            );
            servicioAutorizacion.actualizarEstado(
                    primera.getId(), EstadoAutorizacion.EN_GESTION, "Soportes enviados a la EPS.");
        }
    }
}
