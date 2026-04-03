package co.edu.uptcsoft.servicio;

import co.edu.uptcsoft.excepcion.EntradaInvalidaException;
import co.edu.uptcsoft.excepcion.RecursoNoEncontradoException;
import co.edu.uptcsoft.modelo.Medico;
import co.edu.uptcsoft.persistencia.RepositorioMedicoJson;

import java.util.List;

/**
 * Gestiona la consulta de medicos cargados desde JSON.
 */
public class ServicioMedico {

    /** Repositorio de medicos. */
    private final RepositorioMedicoJson repositorioMedico;

    /**
     * Crea el servicio con su repositorio asociado.
     *
     * @param repositorioMedico repositorio de medicos.
     */
    public ServicioMedico(RepositorioMedicoJson repositorioMedico) {
        this.repositorioMedico = repositorioMedico;
    }

    /**
     * Lista todos los medicos disponibles.
     *
     * @return medicos cargados.
     */
    public List<Medico> listarMedicos() {
        return repositorioMedico.listar();
    }

    /**
     * Busca un medico por su identificador.
     *
     * @param id identificador del medico.
     * @return medico encontrado.
     */
    public Medico buscarPorId(String id) {
        validarTexto(id, "El id del medico es obligatorio.");
        return repositorioMedico.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un medico con id " + id));
    }

    /**
     * Filtra medicos por nombre o especialidad.
     *
     * @param criterio texto de busqueda.
     * @return medicos que coinciden con el criterio.
     */
    public List<Medico> buscarPorNombreOEspecialidad(String criterio) {
        validarTexto(criterio, "El criterio de busqueda del medico es obligatorio.");
        String criterioNormalizado = criterio.trim().toLowerCase();
        return repositorioMedico.listar().stream()
                .filter(medico -> medico.getNombreCompleto().toLowerCase().contains(criterioNormalizado)
                        || medico.getEspecialidad().toLowerCase().contains(criterioNormalizado))
                .toList();
    }

    /**
     * Valida que un texto obligatorio tenga contenido.
     *
     * @param valor texto a validar.
     * @param mensaje mensaje de error.
     */
    private void validarTexto(String valor, String mensaje) {
        if (valor == null || valor.isBlank()) {
            throw new EntradaInvalidaException(mensaje);
        }
    }
}
