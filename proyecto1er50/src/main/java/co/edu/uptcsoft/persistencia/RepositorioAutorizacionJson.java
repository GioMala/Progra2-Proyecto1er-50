package co.edu.uptcsoft.persistencia;

import co.edu.uptcsoft.modelo.Autorizacion;

import java.nio.file.Path;

/**
 * Persiste autorizaciones medicas en un archivo JSON.
 */
public class RepositorioAutorizacionJson extends RepositorioJsonBase<Autorizacion> {

    /**
     * Crea el repositorio de autorizaciones.
     *
     * @param rutaArchivo archivo JSON destino.
     */
    public RepositorioAutorizacionJson(Path rutaArchivo) {
        super(rutaArchivo, Autorizacion::getId);
    }

    @Override
    protected Class<Autorizacion[]> obtenerClaseArreglo() {
        return Autorizacion[].class;
    }
}
