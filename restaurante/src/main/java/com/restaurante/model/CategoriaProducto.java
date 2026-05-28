package com.restaurante.model;

/**
 * Clase que representa una Categoría de Producto.
 * Agrupa los productos del menú por tipo o área.
 */
public class CategoriaProducto {

    private int id;
    private String nombreAncla;
    private String areaDestino;

    public CategoriaProducto() {}

    public CategoriaProducto(int id, String nombreAncla, String areaDestino) {
        this.id = id;
        this.nombreAncla = nombreAncla;
        this.areaDestino = areaDestino;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombreAncla() { return nombreAncla; }
    public void setNombreAncla(String nombreAncla) { this.nombreAncla = nombreAncla; }

    public String getAreaDestino() { return areaDestino; }
    public void setAreaDestino(String areaDestino) { this.areaDestino = areaDestino; }

    @Override
    public String toString() {
        return "CategoriaProducto{id=" + id + ", nombreAncla='" + nombreAncla + "', areaDestino='" + areaDestino + "'}";
    }
}
