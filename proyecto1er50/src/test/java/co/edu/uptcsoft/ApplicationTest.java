package co.edu.uptcsoft;

import co.edu.uptcsoft.enums.EstadoAutorizacion;
import co.edu.uptcsoft.modelo.Autorizacion;
import co.edu.uptcsoft.modelo.Paciente;
import co.edu.uptcsoft.modelo.Secretaria;
import co.edu.uptcsoft.persistencia.RepositorioAutorizacionJson;
import co.edu.uptcsoft.persistencia.RepositorioSecretariaJson;
import co.edu.uptcsoft.servicio.ServicioAutorizacion;
import co.edu.uptcsoft.servicio.ServicioSecretaria;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Verifica el flujo principal de registro y actualizacion de autorizaciones.
 */
class ApplicationTest {

    /**
     * Comprueba que una autorizacion se registra y cambia de estado.
     *
     * @throws Exception error inesperado del sistema de archivos temporal.
     */
    @Test
    void deberiaRegistrarYActualizarAutorizacion() throws Exception {
        Path directorioTemporal = Files.createTempDirectory("autorizaciones-test");

        RepositorioSecretariaJson repositorioSecretaria = new RepositorioSecretariaJson(
                directorioTemporal.resolve("secretarias.json"));
        RepositorioAutorizacionJson repositorioAutorizacion = new RepositorioAutorizacionJson(
                directorioTemporal.resolve("autorizaciones.json"));

        ServicioSecretaria servicioSecretaria = new ServicioSecretaria(repositorioSecretaria);
        servicioSecretaria.registrarSecretaria(
                new Secretaria("SEC-01", "Ana Ruiz", "ana.ruiz@clinica.com", "Consulta externa"));

        ServicioAutorizacion servicioAutorizacion = new ServicioAutorizacion(
                repositorioAutorizacion, repositorioSecretaria);

        Autorizacion autorizacion = servicioAutorizacion.registrarAutorizacion(
                new Paciente("PAC-01", "Juan Torres", "123456", "Famisanar"),
                "Ecografia abdominal",
                "SEC-01",
                "Paciente con orden prioritaria"
        );

        servicioAutorizacion.actualizarEstado(
                autorizacion.getId(), EstadoAutorizacion.APROBADA, "Aprobada por la EPS");

        Autorizacion recuperada = servicioAutorizacion.obtenerPorId(autorizacion.getId());
        assertNotNull(recuperada);
        assertEquals(EstadoAutorizacion.APROBADA, recuperada.getEstado());
        assertEquals(1, servicioAutorizacion.listarPorSecretaria("SEC-01").size());
    }
}
