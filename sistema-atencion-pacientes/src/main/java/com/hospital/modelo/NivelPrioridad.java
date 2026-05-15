package com.hospital.modelo;

/**
 * Enum que define los niveles de prioridad de atención.
 * 1 = MÁS URGENTE, 4 = MENOS URGENTE
 */
public enum NivelPrioridad {
    CRITICAL(1, "🔴 CRÍTICO"),
    HIGH(2, "🟠 ALTO"),
    MEDIUM(3, "🟡 MEDIO"),
    LOW(4, "🟢 BAJO");

    private final int valor;
    private final String descripcion;

    NivelPrioridad(int valor, String descripcion) {
        this.valor = valor;
        this.descripcion = descripcion;
    }

    public int getValor() {
        return valor;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}