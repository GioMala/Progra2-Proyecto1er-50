package co.edu.uptcsoft.persistencia;

import java.util.List;
import java.util.Optional;

/**
 * Define las operaciones basicas de un repositorio persistente.
 *
 * @param <T> tipo de entidad administrada.
 */
public interface RepositorioJson<T> {

    /**
     * Lista todas las entidades almacenadas.
     *
     * @return copia de las entidades persistidas.
     */
    List<T> listar();

    /**
     * Busca una entidad por su identificador.
     *
     * @param id identificador unico.
     * @return entidad encontrada si existe.
     */
    Optional<T> buscarPorId(String id);

    /**
     * Guarda o actualiza una entidad y persiste el cambio.
     *
     * @param entidad entidad a almacenar.
     */
    void guardar(T entidad);
}
