package com.hospital.modelo;

import java.time.LocalDateTime;

/**
 * Clase que representa un paciente en el sistema.
 */
public class Paciente implements Comparable<Paciente> {

    // Estados posibles del paciente
    public enum EstadoPaciente {
        EN_ESPERA, EN_ATENCION, ATENDIDO
    }

    private static int contadorId = 1;
    private int id;
    private String nombre;
    private int edad;
    private String dpi;
    private String sintomas;
    private NivelPrioridad nivelPrioridad;
    private LocalDateTime fechaIngreso;
    private LocalDateTime fechaAtencion;
    private EstadoPaciente estado;

    // ==================== CONSTRUCTOR ====================

    public Paciente(String nombre, int edad, String dpi, String sintomas, NivelPrioridad nivelPrioridad) {
        this.id = contadorId++;
        this.nombre = nombre;
        this.edad = edad;
        this.dpi = dpi;
        this.sintomas = sintomas;
        this.nivelPrioridad = nivelPrioridad;
        this.fechaIngreso = LocalDateTime.now();
        this.estado = EstadoPaciente.EN_ESPERA;
    }

    // ==================== GETTERS ====================

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getDpi() {
        return dpi;
    }

    public String getSintomas() {
        return sintomas;
    }

    public NivelPrioridad getNivelPrioridad() {
        return nivelPrioridad;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public LocalDateTime getFechaAtencion() {
        return fechaAtencion;
    }

    public EstadoPaciente getEstado() {
        return estado;
    }

    // ==================== SETTERS ====================

    public void setEstado(EstadoPaciente estado) {
        this.estado = estado;
    }

    public void setFechaAtencion(LocalDateTime fechaAtencion) {
        this.fechaAtencion = fechaAtencion;
    }

    // ==================== COMPARABLE ====================

    /**
     * Compara pacientes por nivel de prioridad.
     * Retorna valor negativo si este tiene MÁS prioridad (valor menor).
     */
    @Override
    public int compareTo(Paciente otro) {
        return Integer.compare(this.nivelPrioridad.getValor(), otro.nivelPrioridad.getValor());
    }

    // ==================== TOSTRING ====================

    @Override
    public String toString() {
        return "Paciente{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", dpi='" + dpi + '\'' +
                ", prioridad=" + nivelPrioridad +
                ", estado=" + estado +
                '}';
    }
}