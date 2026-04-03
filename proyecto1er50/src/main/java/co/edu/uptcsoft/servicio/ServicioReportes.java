package co.edu.uptcsoft.servicio;

import co.edu.uptcsoft.enums.EstadoAutorizacion;
import co.edu.uptcsoft.modelo.Autorizacion;
import co.edu.uptcsoft.modelo.Secretaria;

import java.util.List;

/**
 * Genera reportes de consola a partir de la informacion del sistema.
 */
public class ServicioReportes {

    /** Servicio de autorizaciones para obtener indicadores. */
    private final ServicioAutorizacion servicioAutorizacion;

    /** Servicio de secretarias para consolidar carga laboral. */
    private final ServicioSecretaria servicioSecretaria;

    /**
     * Crea el servicio de reportes.
     *
     * @param servicioAutorizacion servicio principal de autorizaciones.
     * @param servicioSecretaria servicio de secretarias.
     */
    public ServicioReportes(ServicioAutorizacion servicioAutorizacion,
                            ServicioSecretaria servicioSecretaria) {
        this.servicioAutorizacion = servicioAutorizacion;
        this.servicioSecretaria = servicioSecretaria;
    }

    /**
     * Construye un reporte general con totales y carga por secretaria.
     *
     * @return texto listo para imprimir en consola.
     */
    public String generarReporteGeneral() {
        StringBuilder reporte = new StringBuilder();
        reporte.append("\n===== REPORTE GENERAL DE AUTORIZACIONES =====\n");
        reporte.append("Total registradas: ").append(servicioAutorizacion.listarAutorizaciones().size()).append('\n');
        reporte.append("Pendientes: ").append(servicioAutorizacion.contarPorEstado(EstadoAutorizacion.PENDIENTE)).append('\n');
        reporte.append("En gestion: ").append(servicioAutorizacion.contarPorEstado(EstadoAutorizacion.EN_GESTION)).append('\n');
        reporte.append("Aprobadas: ").append(servicioAutorizacion.contarPorEstado(EstadoAutorizacion.APROBADA)).append('\n');
        reporte.append("Rechazadas: ").append(servicioAutorizacion.contarPorEstado(EstadoAutorizacion.RECHAZADA)).append('\n');
        reporte.append("\n--- Carga por secretaria ---\n");

        for (Secretaria secretaria : servicioSecretaria.listarSecretarias()) {
            List<Autorizacion> carga = servicioAutorizacion.listarPorSecretaria(secretaria.getId());
            reporte.append(secretaria.getNombreCompleto())
                    .append(" [").append(secretaria.getArea()).append("]")
                    .append(": ").append(carga.size()).append(" autorizacion(es)\n");
        }
        return reporte.toString();
    }
}
