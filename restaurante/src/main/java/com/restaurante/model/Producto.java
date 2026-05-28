package com.restaurante.model;

/**
 * Clase que representa un Producto del menú del restaurante.
 * Pertenece a una CategoriaProducto.
 */
public class Producto {

    private int id;
    private String nombre;
    private String descripcion;
    private double precioVenta;
    private boolean disponibilidad;

    private CategoriaProducto categoria;

    public Producto() {}

    public Producto(int id, String nombre, String descripcion, double precioVenta, boolean disponibilidad) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioVenta = precioVenta;
        this.disponibilidad = disponibilidad;
    }

    public void actualizarStock(boolean estado) {
        this.disponibilidad = estado;
        System.out.println("Stock del producto '" + nombre + "' actualizado a: " + (estado ? "DISPONIBLE" : "NO DISPONIBLE"));
    }

    public void modificarPrecio(double nuevoPrecio) {
        if (nuevoPrecio > 0) {
            this.precioVenta = nuevoPrecio;
            System.out.println("Precio de '" + nombre + "' actualizado a: $" + nuevoPrecio);
        }
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }

    public boolean isDisponibilidad() { return disponibilidad; }
    public void setDisponibilidad(boolean disponibilidad) { this.disponibilidad = disponibilidad; }

    public CategoriaProducto getCategoria() { return categoria; }
    public void setCategoria(CategoriaProducto categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        return "Producto{id=" + id + ", nombre='" + nombre + "', precio=" + precioVenta + ", disponible=" + disponibilidad + "}";
    }
}
