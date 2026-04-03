package co.edu.uptcsoft.servicio;

import co.edu.uptcsoft.enums.EstadoAutorizacion;
import co.edu.uptcsoft.excepcion.EntradaInvalidaException;
import co.edu.uptcsoft.excepcion.RecursoNoEncontradoException;
import co.edu.uptcsoft.modelo.Autorizacion;
import co.edu.uptcsoft.modelo.Paciente;
import co.edu.uptcsoft.persistencia.RepositorioAutorizacionJson;
import co.edu.uptcsoft.persistencia.RepositorioSecretariaJson;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/**
 * Orquesta el ciclo de vida de las autorizaciones medicas.
 */
public class ServicioAutorizacion {

    /** Repositorio de autorizaciones. */
    private final RepositorioAutorizacionJson repositorioAutorizacion;

    /** Repositorio de secretarias para validar asignaciones. */
    private final RepositorioSecretariaJson repositorioSecretaria;

    /**
     * Crea el servicio con sus dependencias de persistencia.
     *
     * @param repositorioAutorizacion repositorio de autorizaciones.
     * @param repositorioSecretaria repositorio de secretarias.
     */
    public ServicioAutorizacion(RepositorioAutorizacionJson repositorioAutorizacion,
                                RepositorioSecretariaJson repositorioSecretaria) {
        this.repositorioAutorizacion = repositorioAutorizacion;
        this.repositorioSecretaria = repositorioSecretaria;
    }

    /**
     * Registra una autorizacion nueva y la persiste inmediatamente.
     *
     * @param paciente paciente solicitante.
     * @param procedimiento procedimiento solicitado.
     * @param idSecretaria secretaria responsable inicial.
     * @param observacion comentario inicial.
     * @return autorizacion creada.
     */
    public Autorizacion registrarAutorizacion(Paciente paciente, String procedimiento,
                                              String idSecretaria, String observacion) {
        validarPaciente(paciente);
        validarTexto(procedimiento, "El procedimiento es obligatorio.");
        validarSecretariaExiste(idSecretaria);

        Autorizacion autorizacion = new Autorizacion(
                UUID.randomUUID().toString(),
                paciente,
                procedimiento.trim(),
                LocalDate.now(),
                EstadoAutorizacion.PENDIENTE,
                idSecretaria,
                normalizarTexto(observacion)
        );
        repositorioAutorizacion.guardar(autorizacion);
        return autorizacion;
    }

    /**
     * Reasigna una autorizacion a otra secretaria.
     *
     * @param idAutorizacion autorizacion a actualizar.
     * @param idSecretaria nuevo responsable.
     */
    public void asignarSecretaria(String idAutorizacion, String idSecretaria) {
        validarSecretariaExiste(idSecretaria);
        Autorizacion autorizacion = obtenerPorId(idAutorizacion);
        autorizacion.setIdSecretariaAsignada(idSecretaria);
        autorizacion.setEstado(EstadoAutorizacion.EN_GESTION);
        repositorioAutorizacion.guardar(autorizacion);
    }

    /**
     * Actualiza el estado y la observacion de una autorizacion.
     *
     * @param idAutorizacion autorizacion a modificar.
     * @param estado nuevo estado.
     * @param observacion comentario de seguimiento.
     */
    public void actualizarEstado(String idAutorizacion, EstadoAutorizacion estado, String observacion) {
        if (estado == null) {
            throw new EntradaInvalidaException("El estado de la autorizacion es obligatorio.");
        }
        Autorizacion autorizacion = obtenerPorId(idAutorizacion);
        autorizacion.setEstado(estado);
        autorizacion.setObservacion(normalizarTexto(observacion));
        repositorioAutorizacion.guardar(autorizacion);
    }

    /**
     * Lista todas las autorizaciones ordenadas por fecha descendente.
     *
     * @return autorizaciones registradas.
     */
    public List<Autorizacion> listarAutorizaciones() {
        return repositorioAutorizacion.listar().stream()
                .sorted(Comparator.comparing(Autorizacion::getFechaSolicitud).reversed())
                .toList();
    }

    /**
     * Consulta autorizaciones asignadas a una secretaria especifica.
     *
     * @param idSecretaria secretaria consultada.
     * @return autorizaciones de su carga laboral.
     */
    public List<Autorizacion> listarPorSecretaria(String idSecretaria) {
        validarSecretariaExiste(idSecretaria);
        return repositorioAutorizacion.listar().stream()
                .filter(autorizacion -> idSecretaria.equals(autorizacion.getIdSecretariaAsignada()))
                .sorted(Comparator.comparing(Autorizacion::getFechaSolicitud))
                .toList();
    }

    /**
     * Obtiene una autorizacion por id.
     *
     * @param idAutorizacion identificador buscado.
     * @return autorizacion encontrada.
     */
    public Autorizacion obtenerPorId(String idAutorizacion) {
        return repositorioAutorizacion.buscarPorId(idAutorizacion)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe una autorizacion con id " + idAutorizacion));
    }

    /**
     * Cuenta las autorizaciones en un estado especifico.
     *
     * @param estado estado a filtrar.
     * @return total encontrado.
     */
    public long contarPorEstado(EstadoAutorizacion estado) {
        return repositorioAutorizacion.listar().stream()
                .filter(autorizacion -> autorizacion.getEstado() == estado)
                .count();
    }

    /**
     * Valida que la secretaria exista antes de asignar trabajo.
     *
     * @param idSecretaria id de la secretaria.
     */
    private void validarSecretariaExiste(String idSecretaria) {
        validarTexto(idSecretaria, "La secretaria asignada es obligatoria.");
        repositorioSecretaria.buscarPorId(idSecretaria)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe una secretaria con id " + idSecretaria));
    }

    /**
     * Valida que el paciente tenga informacion esencial.
     *
     * @param paciente paciente a validar.
     */
    private void validarPaciente(Paciente paciente) {
        if (paciente == null) {
            throw new EntradaInvalidaException("El paciente es obligatorio.");
        }
        validarTexto(paciente.getId(), "El id del paciente es obligatorio.");
        validarTexto(paciente.getNombreCompleto(), "El nombre del paciente es obligatorio.");
        validarTexto(paciente.getDocumento(), "El documento del paciente es obligatorio.");
        validarTexto(paciente.getEps(), "La EPS del paciente es obligatoria.");
    }

    /**
     * Valida textos de entrada obligatorios.
     *
     * @param valor texto a validar.
     * @param mensaje mensaje de error.
     */
    private void validarTexto(String valor, String mensaje) {
        if (valor == null || valor.isBlank()) {
            throw new EntradaInvalidaException(mensaje);
        }
    }

    /**
     * Limpia textos opcionales antes de persistirlos.
     *
     * @param valor texto original.
     * @return texto limpio o mensaje por defecto.
     */
    private String normalizarTexto(String valor) {
        return (valor == null || valor.isBlank()) ? "Sin observaciones." : valor.trim();
    }
}
