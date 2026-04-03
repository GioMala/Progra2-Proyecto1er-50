package co.edu.uptcsoft.servicio;

import co.edu.uptcsoft.excepcion.EntradaInvalidaException;
import co.edu.uptcsoft.excepcion.RecursoNoEncontradoException;
import co.edu.uptcsoft.modelo.Cup;
import co.edu.uptcsoft.persistencia.RepositorioCupJson;

import java.util.List;

/**
 * Gestiona consultas del catalogo CUPS institucional.
 */
public class ServicioCup {

    /** Repositorio del catalogo CUPS. */
    private final RepositorioCupJson repositorioCup;

    /**
     * Crea el servicio con su repositorio.
     *
     * @param repositorioCup repositorio de CUPS.
     */
    public ServicioCup(RepositorioCupJson repositorioCup) {
        this.repositorioCup = repositorioCup;
    }

    /**
     * Busca un registro CUPS por su codigo exacto.
     *
     * @param codigo codigo del procedimiento.
     * @return registro encontrado.
     */
    public Cup buscarPorCodigo(String codigo) {
        validarTexto(codigo, "El codigo CUPS es obligatorio.");
        return repositorioCup.buscarPorId(codigo)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un CUPS con codigo " + codigo));
    }

    /**
     * Filtra registros CUPS por nombre o codigo parcial.
     *
     * @param criterio texto de busqueda.
     * @return registros que coinciden.
     */
    public List<Cup> buscarPorNombreOCodigo(String criterio) {
        validarTexto(criterio, "El criterio de busqueda del CUPS es obligatorio.");
        String criterioNormalizado = criterio.trim().toLowerCase();
        return repositorioCup.listar().stream()
                .filter(cup -> cup.getCodigo().toLowerCase().contains(criterioNormalizado)
                        || cup.getCodigoSinPuntos().toLowerCase().contains(criterioNormalizado)
                        || cup.getNombre().toLowerCase().contains(criterioNormalizado))
                .limit(30)
                .toList();
    }

    /**
     * Lista un conjunto reducido de registros para visualizacion rapida.
     *
     * @return primeros registros del catalogo.
     */
    public List<Cup> listarPrimerosRegistros() {
        return repositorioCup.listar().stream().limit(20).toList();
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
