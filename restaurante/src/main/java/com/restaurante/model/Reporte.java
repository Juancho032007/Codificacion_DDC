package com.restaurante.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un Reporte generado por el sistema.
 * Permite compilar ventas y exportar en PDF.
 */
public class Reporte {

    private int id;
    private String tipoReporte;
    private LocalDateTime fechaGeneracion;

    public Reporte() {
        this.fechaGeneracion = LocalDateTime.now();
    }

    public Reporte(int id, String tipoReporte) {
        this();
        this.id = id;
        this.tipoReporte = tipoReporte;
    }

    public List<Venta> compilarDatosVenta(LocalDateTime inicio, LocalDateTime fin) {
        // Lógica real consultaría la base de datos filtrando por rango de fechas
        System.out.println("Compilando ventas desde " + inicio + " hasta " + fin);
        return new ArrayList<>();
    }

    public String exportarPDF() {
        String ruta = "/reportes/reporte_" + id + "_" + fechaGeneracion.toLocalDate() + ".pdf";
        System.out.println("Reporte exportado en: " + ruta);
        return ruta;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTipoReporte() { return tipoReporte; }
    public void setTipoReporte(String tipoReporte) { this.tipoReporte = tipoReporte; }

    public LocalDateTime getFechaGeneracion() { return fechaGeneracion; }
    public void setFechaGeneracion(LocalDateTime fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }
}
