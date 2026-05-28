package com.restaurante.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un Pedido en el restaurante.
 * Contiene los detalles del pedido y su estado actual.
 */
public class Pedido {

    private int id;
    private String mesa;
    private String estado;
    private LocalDateTime fechaCreacion;
    private double totalCalculado;

    private List<DetallePedido> detalles;
    private Comanda comanda;

    public Pedido() {
        this.fechaCreacion = LocalDateTime.now();
        this.estado = "ABIERTO";
        this.detalles = new ArrayList<>();
    }

    public Pedido(int id, String mesa, String estado) {
        this();
        this.id = id;
        this.mesa = mesa;
        this.estado = estado;
    }

    public double calcularTotal() {
        this.totalCalculado = detalles.stream()
                .mapToDouble(DetallePedido::calcularSubtotal)
                .sum();
        return this.totalCalculado;
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("Estado del pedido " + id + " cambiado a: " + nuevoEstado);
    }

    public Comanda vincularComanda() {
        if (this.comanda == null) {
            this.comanda = new Comanda();
        }
        return this.comanda;
    }

    public void agregarDetalle(DetallePedido detalle) {
        this.detalles.add(detalle);
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMesa() { return mesa; }
    public void setMesa(String mesa) { this.mesa = mesa; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public double getTotalCalculado() { return totalCalculado; }
    public void setTotalCalculado(double totalCalculado) { this.totalCalculado = totalCalculado; }

    public List<DetallePedido> getDetalles() { return detalles; }
    public void setDetalles(List<DetallePedido> detalles) { this.detalles = detalles; }

    public Comanda getComanda() { return comanda; }
    public void setComanda(Comanda comanda) { this.comanda = comanda; }
}
