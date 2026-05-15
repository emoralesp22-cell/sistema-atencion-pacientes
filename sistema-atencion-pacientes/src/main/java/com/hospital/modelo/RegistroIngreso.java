package com.hospital.modelo;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Clase que registra el historial de atención de un paciente.
 */
public class RegistroIngreso {

    private int id;
    private int idPaciente;
    private String nombrePaciente;
    private LocalDateTime fechaIngreso;
    private LocalDateTime fechaAtencion;
    private LocalDateTime fechaAlta;
    private NivelPrioridad nivelPrioridad;
    private String sintomas;
    private String diagnostico;
    private String notas;

    // ==================== CONSTRUCTOR ====================

    public RegistroIngreso(Paciente paciente) {
        this.idPaciente = paciente.getId();
        this.nombrePaciente = paciente.getNombre();
        this.fechaIngreso = paciente.getFechaIngreso();
        this.nivelPrioridad = paciente.getNivelPrioridad();
        this.sintomas = paciente.getSintomas();
    }

    // ==================== GETTERS ====================

    public int getId() {
        return id;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public LocalDateTime getFechaAtencion() {
        return fechaAtencion;
    }

    public LocalDateTime getFechaAlta() {
        return fechaAlta;
    }

    public NivelPrioridad getNivelPrioridad() {
        return nivelPrioridad;
    }

    public String getSintomas() {
        return sintomas;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public String getNotas() {
        return notas;
    }

    // ==================== SETTERS ====================

    public void setFechaAtencion(LocalDateTime fechaAtencion) {
        this.fechaAtencion = fechaAtencion;
    }

    public void setFechaAlta(LocalDateTime fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    // ==================== CÁLCULOS ====================

    /**
     * Calcula el tiempo de espera en minutos.
     */
    public long calcularTiempoEspera() {
        if (fechaAtencion == null) {
            return -1;
        }
        return ChronoUnit.MINUTES.between(fechaIngreso, fechaAtencion);
    }

    /**
     * Calcula el tiempo de atención en minutos.
     */
    public long calcularTiempoAtencion() {
        if (fechaAtencion == null || fechaAlta == null) {
            return -1;
        }
        return ChronoUnit.MINUTES.between(fechaAtencion, fechaAlta);
    }

    /**
     * Calcula el tiempo total en el hospital en minutos.
     */
    public long calcularTiempoTotal() {
        if (fechaAlta == null) {
            return -1;
        }
        return ChronoUnit.MINUTES.between(fechaIngreso, fechaAlta);
    }

    // ==================== TOSTRING ====================

    @Override
    public String toString() {
        return "RegistroIngreso{" +
                "idPaciente=" + idPaciente +
                ", nombrePaciente='" + nombrePaciente + '\'' +
                ", prioridad=" + nivelPrioridad +
                ", fechaIngreso=" + fechaIngreso +
                ", fechaAtencion=" + fechaAtencion +
                ", tiempoEspera=" + calcularTiempoEspera() + " min" +
                '}';
    }
}
