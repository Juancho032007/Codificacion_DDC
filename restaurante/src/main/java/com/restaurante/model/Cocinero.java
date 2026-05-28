package com.restaurante.model;

/**
 * Clase que representa un Cocinero del restaurante.
 * Gestiona el estado de preparación de los platos.
 */
public class Cocinero extends Usuario {

    private String areaCocina;

    public Cocinero() {
        super();
    }

    public Cocinero(int id, String nombre, String email, String password, String areaCocina) {
        super(id, nombre, email, password, "COCINERO", true);
        this.areaCocina = areaCocina;
    }

    public void actualizarEstadoPlato(int comandaId, String estado) {
        System.out.println("Comanda ID " + comandaId + " actualizada al estado: " + estado);
    }

    // Getters y Setters
    public String getAreaCocina() { return areaCocina; }
    public void setAreaCocina(String areaCocina) { this.areaCocina = areaCocina; }
}
