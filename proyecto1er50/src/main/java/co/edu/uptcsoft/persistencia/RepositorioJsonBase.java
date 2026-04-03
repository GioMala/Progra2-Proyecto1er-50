package co.edu.uptcsoft.persistencia;

import co.edu.uptcsoft.excepcion.PersistenciaException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

/**
 * Implementa persistencia JSON reutilizable para entidades con id.
 *
 * @param <T> tipo de entidad.
 */
public abstract class RepositorioJsonBase<T> implements RepositorioJson<T> {

    /** Ruta del archivo donde se persisten los datos. */
    private final Path rutaArchivo;

    /** Conversor JSON configurado para fechas y formato legible. */
    private final ObjectMapper objectMapper;

    /** Coleccion en memoria sincronizada con el archivo. */
    private final List<T> entidades;

    /** Funcion para obtener el id de una entidad. */
    private final Function<T, String> extractorId;

    /**
     * Crea el repositorio y carga la informacion existente.
     *
     * @param rutaArchivo archivo JSON destino.
     * @param extractorId estrategia para obtener el id.
     */
    protected RepositorioJsonBase(Path rutaArchivo, Function<T, String> extractorId) {
        this.rutaArchivo = rutaArchivo;
        this.extractorId = extractorId;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        this.entidades = cargarDatos();
    }

    /**
     * Define el tipo de arreglo requerido por Jackson.
     *
     * @return clase de arreglo del tipo persistido.
     */
    protected abstract Class<T[]> obtenerClaseArreglo();

    @Override
    public List<T> listar() {
        return new ArrayList<>(entidades);
    }

    @Override
    public Optional<T> buscarPorId(String id) {
        return entidades.stream()
                .filter(entidad -> extractorId.apply(entidad).equals(id))
                .findFirst();
    }

    @Override
    public void guardar(T entidad) {
        Optional<T> existente = buscarPorId(extractorId.apply(entidad));
        existente.ifPresent(entidades::remove);
        entidades.add(entidad);
        persistirDatos();
    }

    /**
     * Carga la informacion del archivo JSON o crea una lista vacia.
     *
     * @return entidades recuperadas del archivo.
     */
    private List<T> cargarDatos() {
        try {
            if (Files.notExists(rutaArchivo)) {
                Files.createDirectories(rutaArchivo.getParent());
                Files.writeString(rutaArchivo, "[]");
            }

            T[] arreglo = objectMapper.readValue(rutaArchivo.toFile(), obtenerClaseArreglo());
            List<T> resultado = new ArrayList<>();
            if (arreglo != null) {
                resultado.addAll(List.of(arreglo));
            }
            return resultado;
        } catch (IOException e) {
            throw new PersistenciaException("No fue posible cargar el archivo " + rutaArchivo, e);
        }
    }

    /**
     * Guarda el estado actual del repositorio en el archivo JSON.
     */
    private void persistirDatos() {
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(rutaArchivo.toFile(), entidades);
        } catch (IOException e) {
            throw new PersistenciaException("No fue posible guardar el archivo " + rutaArchivo, e);
        }
    }
}
