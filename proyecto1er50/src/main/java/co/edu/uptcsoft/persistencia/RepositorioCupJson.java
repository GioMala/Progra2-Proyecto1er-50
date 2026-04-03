package co.edu.uptcsoft.persistencia;

import co.edu.uptcsoft.modelo.Cup;

import java.nio.file.Path;

/**
 * Persiste el catalogo CUPS en un archivo JSON.
 */
public class RepositorioCupJson extends RepositorioJsonBase<Cup> {

    /**
     * Crea el repositorio del catalogo CUPS.
     *
     * @param rutaArchivo archivo JSON destino.
     */
    public RepositorioCupJson(Path rutaArchivo) {
        super(rutaArchivo, Cup::getCodigo);
    }

    @Override
    protected Class<Cup[]> obtenerClaseArreglo() {
        return Cup[].class;
    }
}
