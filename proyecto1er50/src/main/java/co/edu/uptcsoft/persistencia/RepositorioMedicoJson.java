package co.edu.uptcsoft.persistencia;

import co.edu.uptcsoft.modelo.Medico;

import java.nio.file.Path;

/**
 * Persiste medicos en un archivo JSON.
 */
public class RepositorioMedicoJson extends RepositorioJsonBase<Medico> {

    /**
     * Crea el repositorio de medicos.
     *
     * @param rutaArchivo archivo JSON destino.
     */
    public RepositorioMedicoJson(Path rutaArchivo) {
        super(rutaArchivo, Medico::getId);
    }

    @Override
    protected Class<Medico[]> obtenerClaseArreglo() {
        return Medico[].class;
    }
}
