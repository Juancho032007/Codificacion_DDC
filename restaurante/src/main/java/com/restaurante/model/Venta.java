package com.restaurante.model;

import java.time.LocalDateTime;

/**
 * Clase que representa una Venta (transacción de pago).
 * Se genera al liquidar un pedido.
 */
public class Venta {

    private int id;
    private String numeroFactura;
    private LocalDateTime fechaTransaccion;
    private double subtotal;
    private double impuesto;
    private double descuento;
    private double totalFinal;
    private String metodoPago;

    public Venta() {
        this.fechaTransaccion = LocalDateTime.now();
        this.descuento = 0.0;
        this.impuesto = 0.0;
    }

    public Venta(int id, String numeroFactura, String metodoPago, double subtotal) {
        this();
        this.id = id;
        this.numeroFactura = numeroFactura;
        this.metodoPago = metodoPago;
        this.subtotal = subtotal;
        calcularTotal();
    }

    private void calcularTotal() {
        this.totalFinal = (subtotal + impuesto) - descuento;
    }

    public String generarComprobanteDigital() {
        return String.format(
            "=== COMPROBANTE DIGITAL ===\n" +
            "Factura: %s\n" +
            "Fecha: %s\n" +
            "Subtotal: $%.2f\n" +
            "Impuesto: $%.2f\n" +
            "Descuento: $%.2f\n" +
            "TOTAL: $%.2f\n" +
            "Método de pago: %s\n" +
            "==========================",
            numeroFactura, fechaTransaccion, subtotal, impuesto, descuento, totalFinal, metodoPago
        );
    }

    public void aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            this.descuento = subtotal * (porcentaje / 100);
            calcularTotal();
            System.out.println("Descuento del " + porcentaje + "% aplicado: $" + this.descuento);
        }
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNumeroFactura() { return numeroFactura; }
    public void setNumeroFactura(String numeroFactura) { this.numeroFactura = numeroFactura; }

    public LocalDateTime getFechaTransaccion() { return fechaTransaccion; }
    public void setFechaTransaccion(LocalDateTime fechaTransaccion) {
        this.fechaTransaccion = fechaTransaccion;
    }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
        calcularTotal();
    }

    public double getImpuesto() { return impuesto; }
    public void setImpuesto(double impuesto) {
        this.impuesto = impuesto;
        calcularTotal();
    }

    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) {
        this.descuento = descuento;
        calcularTotal();
    }

    public double getTotalFinal() { return totalFinal; }
    public void setTotalFinal(double totalFinal) { this.totalFinal = totalFinal; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
}
