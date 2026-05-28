package com.restaurante.model;

/**
 * Clase que representa un Administrador del sistema.
 * Hereda de Usuario y tiene permisos de gestión global.
 */
public class Administrador extends Usuario {

    public Administrador() {
        super();
    }

    public Administrador(int id, String nombre, String email, String password) {
        super(id, nombre, email, password, "ADMINISTRADOR", true);
    }

    public void gestionarUsuarios() {
        System.out.println("Gestionando usuarios del sistema...");
    }

    public void configurarParametrosSistema() {
        System.out.println("Configurando parámetros del sistema...");
    }

    public void visualizarDashboard() {
        System.out.println("Visualizando dashboard administrativo...");
    }
}
