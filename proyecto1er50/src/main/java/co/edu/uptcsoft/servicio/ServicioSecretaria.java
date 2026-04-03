package co.edu.uptcsoft.servicio;

import co.edu.uptcsoft.excepcion.EntradaInvalidaException;
import co.edu.uptcsoft.excepcion.RecursoNoEncontradoException;
import co.edu.uptcsoft.modelo.Secretaria;
import co.edu.uptcsoft.persistencia.RepositorioSecretariaJson;

import java.util.List;

/**
 * Gestiona la logica de negocio relacionada con secretarias.
 */
public class ServicioSecretaria {

    /** Repositorio encargado de la persistencia de secretarias. */
    private final RepositorioSecretariaJson repositorioSecretaria;

    /**
     * Crea el servicio con su dependencia principal.
     *
     * @param repositorioSecretaria repositorio persistente.
     */
    public ServicioSecretaria(RepositorioSecretariaJson repositorioSecretaria) {
        this.repositorioSecretaria = repositorioSecretaria;
    }

    /**
     * Registra una nueva secretaria validando sus datos.
     *
     * @param secretaria secretaria a registrar.
     */
    public void registrarSecretaria(Secretaria secretaria) {
        validarSecretaria(secretaria);
        repositorioSecretaria.guardar(secretaria);
    }

    /**
     * Lista todas las secretarias registradas.
     *
     * @return secretarias existentes.
     */
    public List<Secretaria> listarSecretarias() {
        return repositorioSecretaria.listar();
    }

    /**
     * Obtiene una secretaria por id o lanza una excepcion si no existe.
     *
     * @param id identificador buscado.
     * @return secretaria encontrada.
     */
    public Secretaria obtenerPorId(String id) {
        return repositorioSecretaria.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe una secretaria con id " + id));
    }

    /**
     * Valida que la secretaria tenga la informacion minima requerida.
     *
     * @param secretaria secretaria a validar.
     */
    private void validarSecretaria(Secretaria secretaria) {
        if (secretaria == null) {
            throw new EntradaInvalidaException("La secretaria no puede ser nula.");
        }
        if (estaVacio(secretaria.getId()) || estaVacio(secretaria.getNombreCompleto())
                || estaVacio(secretaria.getCorreo()) || estaVacio(secretaria.getArea())) {
            throw new EntradaInvalidaException("Todos los datos de la secretaria son obligatorios.");
        }
    }

    /**
     * Indica si una cadena esta vacia o solo contiene espacios.
     *
     * @param valor texto a evaluar.
     * @return true si el valor no aporta contenido.
     */
    private boolean estaVacio(String valor) {
        return valor == null || valor.isBlank();
    }
}
