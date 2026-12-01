package com.masterminds.sate;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final Scanner entrada = new Scanner(System.in);
    private static final GestorSATE sistema = new GestorSATE();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opci贸n: ");
            try {
                switch (opcion) {
                    case 1 -> registrarEstudiante();
                    case 2 -> registrarAsistencia();
                    case 3 -> registrarCalificacion();
                    case 4 -> consultarAlertas();
                    case 5 -> consultarHistorial();
                    case 6 -> solicitarTutoria();
                    case 7 -> listarEstudiantes();
                    case 0 -> System.out.println("Gracias por utilizar SATE-UNIAJC. 隆Hasta pronto!");
                    default -> System.out.println("Opci贸n no v谩lida.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("No se pudo completar la operaci贸n: " + ex.getMessage());
            }
            System.out.println();
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("==================================");
        System.out.println("       SATE-UNIAJC | M脕STER MINDS");
        System.out.println("==================================");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Registrar asistencia");
        System.out.println("3. Registrar calificaci贸n");
        System.out.println("4. Consultar alerta de estudiante");
        System.out.println("5. Consultar historial de asistencia");
        System.out.println("6. Solicitar tutor铆a");
        System.out.println("7. Listar estudiantes");
        System.out.println("0. Salir");
    }

    private static void registrarEstudiante() {
        String id = leerTexto("Identificaci贸n: ");
        String nombre = leerTexto("Nombre completo: ");
        String programa = leerTexto("Programa acad茅mico: ");
        sistema.registrarEstudiante(new Estudiante(id, nombre, programa));
        System.out.println("Estudiante registrado correctamente.");
    }

    private static void registrarAsistencia() {
        String id = leerTexto("Identificaci贸n del estudiante: ");
        String fechaTexto = leerTexto("Fecha (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(fechaTexto);
        String respuesta = leerTexto("驴Asisti贸? (S/N): ");
        boolean presente = respuesta.equalsIgnoreCase("S");
        sistema.registrarAsistencia(id, fecha, presente);
        System.out.println("Asistencia registrada.");
    }

    private static void registrarCalificacion() {
        String id = leerTexto("Identificaci贸n del estudiante: ");
        double nota = leerDecimal("Calificaci贸n (0.0 a 5.0): ");
        sistema.registrarCalificacion(id, nota);
        System.out.println("Calificaci贸n registrada.");
    }

    private static void consultarAlertas() {
        String id = leerTexto("Identificaci贸n del estudiante: ");
        Estudiante e = sistema.buscarEstudiante(id);
        if (e == null) throw new IllegalArgumentException("No se encontr贸 el estudiante.");
        Alerta alerta = sistema.consultarAlerta(id);
        System.out.println("Estudiante: " + e.getNombre());
        System.out.printf("Inasistencia: %.2f%%%n", e.calcularPorcentajeInasistencia());
        System.out.printf("Promedio: %.2f%n", e.calcularPromedio());
        System.out.println("Resultado: " + alerta);
    }

    private static void consultarHistorial() {
        String id = leerTexto("Identificaci贸n del estudiante: ");
        Estudiante e = sistema.buscarEstudiante(id);
        if (e == null) throw new IllegalArgumentException("No se encontr贸 el estudiante.");
        System.out.println("Historial de " + e.getNombre() + ":");
        if (e.getAsistencias().isEmpty()) System.out.println("No hay registros.");
        for (RegistroAsistencia r : e.getAsistencias()) {
            System.out.println(r.getFecha() + " - " + (r.isPresente() ? "Presente" : "Ausente"));
        }
    }

    private static void solicitarTutoria() {
        String id = leerTexto("Identificaci贸n del estudiante: ");
        String motivo = leerTexto("Motivo de la tutor铆a: ");
        sistema.solicitarTutoria(id, motivo);
        System.out.println("Solicitud de tutor铆a registrada.");
    }

    private static void listarEstudiantes() {
        if (sistema.listarEstudiantes().isEmpty()) {
            System.out.println("Todav铆a no hay estudiantes registrados.");
            return;
        }
        for (Estudiante e : sistema.listarEstudiantes()) {
            System.out.printf("%s | %s | %s%n", e.getIdentificacion(), e.getNombre(), e.getPrograma());
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try { return Integer.parseInt(leerTexto(mensaje)); }
            catch (NumberFormatException ex) { System.out.println("Ingrese un n煤mero entero v谩lido."); }
        }
    }

    private static double leerDecimal(String mensaje) {
        while (true) {
            try { return Double.parseDouble(leerTexto(mensaje).replace(',', '.')); }
            catch (NumberFormatException ex) { System.out.println("Ingrese un n煤mero v谩lido."); }
        }
    }
}

