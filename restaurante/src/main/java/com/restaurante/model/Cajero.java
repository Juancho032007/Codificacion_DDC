package com.restaurante.model;

/**
 * Clase que representa un Cajero del restaurante.
 * Procesa los pagos y cuadra la caja.
 */
public class Cajero extends Usuario {

    private String turnoCaja;

    public Cajero() {
        super();
    }

    public Cajero(int id, String nombre, String email, String password, String turnoCaja) {
        super(id, nombre, email, password, "CAJERO", true);
        this.turnoCaja = turnoCaja;
    }

    public Venta procesarPago(Pedido pedido, String metodo) {
        Venta venta = new Venta();
        venta.setMetodoPago(metodo);
        venta.setSubtotal(pedido.getTotalCalculado());
        System.out.println("Pago procesado con método: " + metodo);
        return venta;
    }

    public double cuadrarCaja() {
        System.out.println("Cuadrando caja del turno: " + turnoCaja);
        return 0.0; // Lógica de negocio real iría aquí
    }

    // Getters y Setters
    public String getTurnoCaja() { return turnoCaja; }
    public void setTurnoCaja(String turnoCaja) { this.turnoCaja = turnoCaja; }
}
