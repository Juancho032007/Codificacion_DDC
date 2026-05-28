package com.restaurante.model;

import java.time.LocalDateTime;

/**
 * Clase abstracta base para todos los usuarios del sistema.
 */
public abstract class Usuario {

    private int id;
    private String nombre;
    private String email;
    private String password;
    private String rol;
    private boolean estado;
    private LocalDateTime fechaCreacion;

    public Usuario() {}

    public Usuario(int id, String nombre, String email, String password, String rol, boolean estado) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.rol = rol;
        this.estado = estado;
        this.fechaCreacion = LocalDateTime.now();
    }

    public boolean autenticar(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public boolean cambiarPassword(String nueva) {
        if (nueva != null && !nueva.isEmpty()) {
            this.password = nueva;
            return true;
        }
        return false;
    }

    public boolean actualizarPerfil(String nombre, String email) {
        if (nombre != null && email != null) {
            this.nombre = nombre;
            this.email = email;
            return true;
        }
        return false;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}
