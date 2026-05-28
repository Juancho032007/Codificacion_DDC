package com.restaurante.model;

import java.time.LocalDateTime;

/**
 * Clase que representa una Comanda de cocina.
 * Es la orden que recibe el área de cocina para preparar los platos.
 */
public class Comanda {

    private int id;
    private int numeroOrden;
    private String estadoPreparacion;
    private LocalDateTime horaImpresion;

    public Comanda() {
        this.horaImpresion = LocalDateTime.now();
        this.estadoPreparacion = "PENDIENTE";
    }

    public Comanda(int id, int numeroOrden) {
        this();
        this.id = id;
        this.numeroOrden = numeroOrden;
    }

    public void notificarListo() {
        this.estadoPreparacion = "LISTO";
        System.out.println("Comanda #" + numeroOrden + " marcada como LISTA.");
    }

    public void agregarNotaEspecial(String nota) {
        System.out.println("Nota especial agregada a comanda #" + numeroOrden + ": " + nota);
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getNumeroOrden() { return numeroOrden; }
    public void setNumeroOrden(int numeroOrden) { this.numeroOrden = numeroOrden; }

    public String getEstadoPreparacion() { return estadoPreparacion; }
    public void setEstadoPreparacion(String estadoPreparacion) {
        this.estadoPreparacion = estadoPreparacion;
    }

    public LocalDateTime getHoraImpresion() { return horaImpresion; }
    public void setHoraImpresion(LocalDateTime horaImpresion) { this.horaImpresion = horaImpresion; }
}
