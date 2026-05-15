package com.hospital.modelo;

import java.util.PriorityQueue;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 * Estructura de datos: Cola de Prioridades.
 * Ordena automáticamente los pacientes por nivel de urgencia.
 */
public class ColaPrioridad {

    private PriorityQueue<Paciente> cola;

    // ==================== CONSTRUCTOR ====================

    public ColaPrioridad() {
        // PriorityQueue usa Comparable de Paciente para ordenar
        this.cola = new PriorityQueue<>();
    }

    // ==================== OPERACIONES PRINCIPALES ====================

    /**
     * Agrega un paciente a la cola.
     * Se ordena automáticamente por prioridad.
     */
    public void agregarPaciente(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("El paciente no puede ser nulo");
        }
        cola.add(paciente);
        System.out.println("✅ Paciente agregado: " + paciente.getNombre() + 
                         " - Prioridad: " + paciente.getNivelPrioridad());
    }

    /**
     * Retorna y elimina el paciente más urgente.
     * Retorna null si no hay pacientes.
     */
    public Paciente atenderPaciente() {
        if (cola.isEmpty()) {
            System.out.println("⚠️ No hay pacientes en espera");
            return null;
        }
        Paciente paciente = cola.poll();
        paciente.setEstado(Paciente.EstadoPaciente.ATENDIDO);
        System.out.println("🏥 Atendiendo a: " + paciente.getNombre());
        return paciente;
    }

    /**
     * Retorna el paciente más urgente SIN eliminarlo.
     */
    public Paciente verPrimero() {
        return cola.peek();
    }

    /**
     * Retorna la cantidad de pacientes en espera.
     */
    public int obtenerCantidad() {
        return cola.size();
    }

    /**
     * Verifica si la cola está vacía.
     */
    public boolean estaVacia() {
        return cola.isEmpty();
    }

    // ==================== BÚSQUEDAS Y REPORTES ====================

    /**
     * Retorna todos los pacientes ordenados por prioridad.
     */
    public List<Paciente> obtenerTodosPacientes() {
        return new ArrayList<>(cola);
    }

    /**
     * Busca pacientes por nivel de prioridad.
     */
    public List<Paciente> buscarPorPrioridad(NivelPrioridad prioridad) {
        return cola.stream()
                .filter(p -> p.getNivelPrioridad() == prioridad)
                .collect(Collectors.toList());
    }

    /**
     * Genera estadísticas de pacientes por prioridad.
     */
    public String obtenerEstadisticas() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n===== ESTADÍSTICAS DE PACIENTES =====\n");
        
        for (NivelPrioridad nivel : NivelPrioridad.values()) {
            long cantidad = cola.stream()
                    .filter(p -> p.getNivelPrioridad() == nivel)
                    .count();
            sb.append(nivel.getDescripcion()).append(": ").append(cantidad).append(" pacientes\n");
        }
        
        sb.append("Total: ").append(cola.size()).append(" pacientes\n");
        sb.append("=====================================\n");
        
        return sb.toString();
    }

    /**
     * Imprime todos los pacientes en orden de prioridad.
     */
    public void mostrarCola() {
        System.out.println("\n===== COLA DE PACIENTES =====");
        if (cola.isEmpty()) {
            System.out.println("No hay pacientes en espera");
            return;
        }
        
        int posicion = 1;
        for (Paciente p : cola) {
            System.out.println(posicion + ". " + p.getNombre() + " - " + 
                             p.getNivelPrioridad().getDescripcion());
            posicion++;
        }
        System.out.println("=============================\n");
    }

    /**
     * Vacía completamente la cola.
     */
    public void vaciar() {
        cola.clear();
        System.out.println("⚠️ Cola vaciada");
    }
}