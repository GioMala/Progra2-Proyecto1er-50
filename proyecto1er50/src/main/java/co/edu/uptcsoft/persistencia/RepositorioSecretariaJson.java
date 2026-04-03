package co.edu.uptcsoft.persistencia;

import co.edu.uptcsoft.modelo.Secretaria;

import java.nio.file.Path;

/**
 * Persiste secretarias en un archivo JSON.
 */
public class RepositorioSecretariaJson extends RepositorioJsonBase<Secretaria> {

    /**
     * Crea el repositorio de secretarias.
     *
     * @param rutaArchivo archivo JSON destino.
     */
    public RepositorioSecretariaJson(Path rutaArchivo) {
        super(rutaArchivo, Secretaria::getId);
    }

    @Override
    protected Class<Secretaria[]> obtenerClaseArreglo() {
        return Secretaria[].class;
    }
}
