package com.restaurante.model;

/**
 * Clase que representa el detalle (línea) de un Pedido.
 * Contiene el producto, cantidad y precio histórico.
 */
public class DetallePedido {

    private int id;
    private int cantidad;
    private double precioUnitarioHistorico;
    private String observaciones;

    private Producto producto;

    public DetallePedido() {}

    public DetallePedido(int id, int cantidad, double precioUnitarioHistorico, String observaciones) {
        this.id = id;
        this.cantidad = cantidad;
        this.precioUnitarioHistorico = precioUnitarioHistorico;
        this.observaciones = observaciones;
    }

    public double calcularSubtotal() {
        return this.cantidad * this.precioUnitarioHistorico;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getPrecioUnitarioHistorico() { return precioUnitarioHistorico; }
    public void setPrecioUnitarioHistorico(double precioUnitarioHistorico) {
        this.precioUnitarioHistorico = precioUnitarioHistorico;
    }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) {
        this.producto = producto;
        // Al asignar producto, toma el precio actual como precio histórico
        if (producto != null) {
            this.precioUnitarioHistorico = producto.getPrecioVenta();
        }
    }
}
