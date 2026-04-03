package co.edu.uptcsoft.vista;

import co.edu.uptcsoft.controlador.ControladorAutorizaciones;
import co.edu.uptcsoft.enums.EstadoAutorizacion;
import co.edu.uptcsoft.excepcion.EntradaInvalidaException;
import co.edu.uptcsoft.excepcion.PersistenciaException;
import co.edu.uptcsoft.excepcion.RecursoNoEncontradoException;
import co.edu.uptcsoft.modelo.Autorizacion;
import co.edu.uptcsoft.modelo.Cup;
import co.edu.uptcsoft.modelo.Medico;
import co.edu.uptcsoft.modelo.Paciente;
import co.edu.uptcsoft.modelo.Secretaria;

import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

/**
 * Provee una interfaz de consola sencilla para operar el sistema.
 */
public class ConsolaAutorizaciones {

    /** Controlador que conecta la vista con la logica del sistema. */
    private final ControladorAutorizaciones controlador;

    /** Lector de entrada de consola. */
    private final Scanner scanner;

    /**
     * Crea la consola con los servicios necesarios.
     */
    public ConsolaAutorizaciones() {
        this(ControladorAutorizaciones.crearPredeterminado(Path.of("data")));
    }

    /**
     * Crea la consola con los servicios necesarios.
     *
     * @param controlador controlador principal del sistema.
     */
    public ConsolaAutorizaciones(ControladorAutorizaciones controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Inicia la experiencia de consola y carga datos de ejemplo si aplica.
     */
    public void iniciar() {
        controlador.cargarDatosInicialesSiEsNecesario();
        mostrarEjemplosDeUso();

        boolean continuar = true;
        while (continuar) {
            try {
                mostrarMenu();
                String opcion = scanner.nextLine();
                switch (opcion) {
                    case "1" -> registrarAutorizacionPorConsola();
                    case "2" -> listarAutorizaciones();
                    case "3" -> asignarAutorizacion();
                    case "4" -> actualizarEstado();
                    case "5" -> mostrarReporte();
                    case "6" -> listarSecretarias();
                    case "7" -> listarMedicos();
                    case "8" -> buscarCups();
                    case "0" -> continuar = false;
                    default -> System.out.println("Opcion invalida. Intente nuevamente.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: El estado ingresado no es valido.");
            } catch (EntradaInvalidaException | RecursoNoEncontradoException | PersistenciaException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Sistema finalizado.");
    }

    /**
     * Muestra las operaciones disponibles.
     */
    private void mostrarMenu() {
        System.out.println("\n===== MENU PRINCIPAL =====");
        System.out.println("1. Registrar autorizacion");
        System.out.println("2. Consultar autorizaciones");
        System.out.println("3. Asignar autorizacion a secretaria");
        System.out.println("4. Actualizar estado de autorizacion");
        System.out.println("5. Generar reporte");
        System.out.println("6. Consultar secretarias");
        System.out.println("7. Consultar medicos");
        System.out.println("8. Buscar CUPS");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    /**
     * Registra una autorizacion leyendo datos desde la consola.
     */
    private void registrarAutorizacionPorConsola() {
        System.out.print("Id del paciente: ");
        String idPaciente = scanner.nextLine();
        System.out.print("Nombre del paciente: ");
        String nombre = scanner.nextLine();
        System.out.print("Documento del paciente: ");
        String documento = scanner.nextLine();
        System.out.print("EPS del paciente: ");
        String eps = scanner.nextLine();
        System.out.print("Procedimiento solicitado: ");
        String procedimiento = scanner.nextLine();
        System.out.print("Id de la secretaria asignada: ");
        String idSecretaria = scanner.nextLine();
        System.out.print("Observacion inicial: ");
        String observacion = scanner.nextLine();

        Paciente paciente = new Paciente(idPaciente, nombre, documento, eps);
        Autorizacion autorizacion = controlador.registrarAutorizacion(
                paciente, procedimiento, idSecretaria, observacion);
        System.out.println("Autorizacion registrada con id: " + autorizacion.getId());
    }

    /**
     * Imprime las autorizaciones almacenadas.
     */
    private void listarAutorizaciones() {
        List<Autorizacion> autorizaciones = controlador.listarAutorizaciones();
        System.out.println("\n===== AUTORIZACIONES REGISTRADAS =====");
        if (autorizaciones.isEmpty()) {
            System.out.println("No hay autorizaciones registradas.");
            return;
        }
        autorizaciones.forEach(autorizacion -> System.out.println(formatearAutorizacion(autorizacion)));
    }

    /**
     * Reasigna una autorizacion a una secretaria.
     */
    private void asignarAutorizacion() {
        System.out.print("Id de la autorizacion: ");
        String idAutorizacion = scanner.nextLine();
        System.out.print("Nuevo id de secretaria: ");
        String idSecretaria = scanner.nextLine();

        controlador.asignarAutorizacion(idAutorizacion, idSecretaria);
        System.out.println("Asignacion actualizada correctamente.");
    }

    /**
     * Cambia el estado de una autorizacion.
     */
    private void actualizarEstado() {
        System.out.print("Id de la autorizacion: ");
        String idAutorizacion = scanner.nextLine();
        System.out.print("Nuevo estado (PENDIENTE, EN_GESTION, APROBADA, RECHAZADA): ");
        EstadoAutorizacion estado = EstadoAutorizacion.valueOf(scanner.nextLine().trim().toUpperCase());
        System.out.print("Observacion: ");
        String observacion = scanner.nextLine();

        controlador.actualizarEstado(idAutorizacion, estado, observacion);
        System.out.println("Estado actualizado correctamente.");
    }

    /**
     * Imprime el reporte general del sistema.
     */
    private void mostrarReporte() {
        System.out.println(controlador.generarReporte());
    }

    /**
     * Imprime las secretarias registradas.
     */
    private void listarSecretarias() {
        System.out.println("\n===== SECRETARIAS =====");
        for (Secretaria secretaria : controlador.listarSecretarias()) {
            System.out.println(secretaria.getId() + " - " + secretaria.getNombreCompleto()
                    + " | " + secretaria.getCorreo() + " | Area: " + secretaria.getArea());
        }
    }

    /**
     * Imprime los medicos registrados en el archivo JSON.
     */
    private void listarMedicos() {
        List<Medico> medicos = controlador.listarMedicos();
        System.out.println("\n===== MEDICOS =====");
        if (medicos.isEmpty()) {
            System.out.println("No hay medicos registrados.");
            return;
        }
        for (Medico medico : medicos) {
            System.out.println(medico.getId() + " - " + medico.getNombreCompleto()
                    + " | Especialidad: " + medico.getEspecialidad()
                    + " | Registro: " + medico.getRegistroMedico());
        }
    }

    /**
     * Busca registros CUPS por nombre o codigo.
     */
    private void buscarCups() {
        System.out.print("Ingrese codigo o nombre del CUPS: ");
        String criterio = scanner.nextLine();
        List<Cup> cups = controlador.buscarCups(criterio);

        System.out.println("\n===== RESULTADOS CUPS =====");
        if (cups.isEmpty()) {
            System.out.println("No se encontraron registros CUPS.");
            return;
        }

        for (Cup cup : cups) {
            System.out.println(cup.getCodigo() + " | " + cup.getNombre() + " | Tipo: " + cup.getTipo());
        }
    }

    /**
     * Muestra un resumen inicial como ejemplo del flujo principal.
     */
    private void mostrarEjemplosDeUso() {
        System.out.println("Sistema de gestion de autorizaciones medicas");
        System.out.println("Se cargaron datos de ejemplo y persistencia automatica en JSON.");
        mostrarReporte();
    }

    /**
     * Construye una linea legible para una autorizacion.
     *
     * @param autorizacion autorizacion a mostrar.
     * @return texto con los datos mas relevantes.
     */
    private String formatearAutorizacion(Autorizacion autorizacion) {
        return autorizacion.getId()
                + " | Paciente: " + autorizacion.getPaciente().getNombreCompleto()
                + " | Procedimiento: " + autorizacion.getProcedimiento()
                + " | Fecha: " + autorizacion.getFechaSolicitud()
                + " | Estado: " + autorizacion.getEstado()
                + " | Secretaria: " + autorizacion.getIdSecretariaAsignada()
                + " | Observacion: " + autorizacion.getObservacion();
    }
}
