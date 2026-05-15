package com.hospital.modelo;

import java.time.LocalDateTime;
import java.util.Scanner;

/**
 * Aplicación principal del Sistema de Atención de Pacientes.
 */
public class App {

    private ColaPrioridad cola;
    private Scanner scanner;

    // ==================== CONSTRUCTOR ====================

    public App() {
        this.cola = new ColaPrioridad();
        this.scanner = new Scanner(System.in);
    }

    // ==================== MENÚ PRINCIPAL ====================

    public void mostrarMenu() {
        boolean salir = false;

        while (!salir) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║  SISTEMA DE ATENCIÓN DE PACIENTES      ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println("1. Registrar nuevo paciente");
            System.out.println("2. Atender siguiente paciente");
            System.out.println("3. Ver paciente en espera");
            System.out.println("4. Mostrar cola de espera");
            System.out.println("5. Estadísticas");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer

                switch (opcion) {
                    case 1:
                        registrarPaciente();
                        break;
                    case 2:
                        atenderPaciente();
                        break;
                    case 3:
                        verPrimero();
                        break;
                    case 4:
                        mostrarCola();
                        break;
                    case 5:
                        mostrarEstadisticas();
                        break;
                    case 6:
                        salir = true;
                        System.out.println("👋 ¡Hasta luego!");
                        break;
                    default:
                        System.out.println("❌ Opción inválida");
                }
            } catch (Exception e) {
                System.out.println("❌ Error: Ingresa un número válido");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    // ==================== OPCIONES DEL MENÚ ====================

    private void registrarPaciente() {
        System.out.println("\n--- REGISTRAR NUEVO PACIENTE ---");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();

        System.out.print("DPI: ");
        String dpi = scanner.nextLine();

        System.out.print("Síntomas: ");
        String sintomas = scanner.nextLine();

        System.out.println("\nNiveles de Prioridad:");
        System.out.println("1. 🔴 CRÍTICO (1)");
        System.out.println("2. 🟠 ALTO (2)");
        System.out.println("3. 🟡 MEDIO (3)");
        System.out.println("4. 🟢 BAJO (4)");
        System.out.print("Selecciona prioridad (1-4): ");

        int prioridad = scanner.nextInt();
        scanner.nextLine();

        NivelPrioridad nivel = switch (prioridad) {
            case 1 -> NivelPrioridad.CRITICAL;
            case 2 -> NivelPrioridad.HIGH;
            case 3 -> NivelPrioridad.MEDIUM;
            case 4 -> NivelPrioridad.LOW;
            default -> NivelPrioridad.LOW;
        };

        Paciente paciente = new Paciente(nombre, edad, dpi, sintomas, nivel);
        cola.agregarPaciente(paciente);
    }

    private void atenderPaciente() {
        Paciente paciente = cola.atenderPaciente();
        if (paciente != null) {
            RegistroIngreso registro = new RegistroIngreso(paciente);
            registro.setFechaAtencion(LocalDateTime.now());
            System.out.println("📋 Registro creado: " + registro);
        }
    }

    private void verPrimero() {
        Paciente paciente = cola.verPrimero();
        if (paciente != null) {
            System.out.println("\n🔴 Próximo a atender:");
            System.out.println("  Nombre: " + paciente.getNombre());
            System.out.println("  Prioridad: " + paciente.getNivelPrioridad());
            System.out.println("  Síntomas: " + paciente.getSintomas());
        } else {
            System.out.println("⚠️ No hay pacientes en espera");
        }
    }

    private void mostrarCola() {
        cola.mostrarCola();
    }

    private void mostrarEstadisticas() {
        System.out.println(cola.obtenerEstadisticas());
    }

    // ==================== MAIN ====================

    public static void main(String[] args) {
        App app = new App();
        app.mostrarMenu();
    }
}