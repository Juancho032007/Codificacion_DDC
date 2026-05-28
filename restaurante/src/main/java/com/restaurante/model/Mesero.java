package com.restaurante.model;

/**
 * Clase que representa un Mesero del restaurante.
 * Puede crear pedidos y gestionar acomodaciones.
 */
public class Mesero extends Usuario {

    private String zonaAsignada;

    public Mesero() {
        super();
    }

    public Mesero(int id, String nombre, String email, String password, String zonaAsignada) {
        super(id, nombre, email, password, "MESERO", true);
        this.zonaAsignada = zonaAsignada;
    }

    public Pedido crearPedido(String mesa) {
        Pedido pedido = new Pedido();
        pedido.setMesa(mesa);
        pedido.setEstado("ABIERTO");
        System.out.println("Pedido creado para la mesa: " + mesa);
        return pedido;
    }

    public void adicionarAcomodacion(int pedidoId) {
        System.out.println("Acomodación adicionada al pedido ID: " + pedidoId);
    }

    // Getters y Setters
    public String getZonaAsignada() { return zonaAsignada; }
    public void setZonaAsignada(String zonaAsignada) { this.zonaAsignada = zonaAsignada; }
}
