package com.restaurante;

import com.restaurante.model.*;

/**
 * Clase principal para demostrar el uso del sistema de restaurante.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE GESTIÓN DE RESTAURANTE ===\n");

        // --- Crear usuarios ---
        Administrador admin = new Administrador(1, "Carlos García", "admin@restaurante.com", "admin123");
        Mesero mesero = new Mesero(2, "Ana López", "ana@restaurante.com", "mesero123", "Zona A");
        Cocinero cocinero = new Cocinero(3, "Luis Martínez", "luis@restaurante.com", "cocina123", "Cocina Caliente");
        Cajero cajero = new Cajero(4, "María Pérez", "maria@restaurante.com", "caja123", "Turno Mañana");

        // --- Autenticar usuario ---
        System.out.println("--- Autenticación ---");
        boolean loginOk = mesero.autenticar("ana@restaurante.com", "mesero123");
        System.out.println("Login mesero: " + (loginOk ? "EXITOSO" : "FALLIDO"));

        // --- Crear categoría y productos ---
        System.out.println("\n--- Productos ---");
        CategoriaProducto categoriaComida = new CategoriaProducto(1, "Platos Principales", "Cocina Caliente");
        Producto producto1 = new Producto(1, "Bandeja Paisa", "Plato típico colombiano", 25000.0, true);
        Producto producto2 = new Producto(2, "Ajiaco Bogotano", "Sopa tradicional", 18000.0, true);
        producto1.setCategoria(categoriaComida);
        producto2.setCategoria(categoriaComida);
        System.out.println(producto1);
        System.out.println(producto2);

        // --- Crear pedido ---
        System.out.println("\n--- Pedido ---");
        Pedido pedido = mesero.crearPedido("Mesa 5");
        pedido.setId(101);

        DetallePedido detalle1 = new DetallePedido(1, 2, producto1.getPrecioVenta(), "Sin picante");
        detalle1.setProducto(producto1);
        DetallePedido detalle2 = new DetallePedido(2, 1, producto2.getPrecioVenta(), "");
        detalle2.setProducto(producto2);

        pedido.agregarDetalle(detalle1);
        pedido.agregarDetalle(detalle2);

        double total = pedido.calcularTotal();
        System.out.println("Total del pedido: $" + total);

        // --- Vincular comanda ---
        System.out.println("\n--- Comanda ---");
        Comanda comanda = pedido.vincularComanda();
        comanda.setId(201);
        comanda.setNumeroOrden(1);
        comanda.agregarNotaEspecial("Mesa VIP, servicio prioritario");

        // Cocinero actualiza estado
        cocinero.actualizarEstadoPlato(comanda.getId(), "EN_PREPARACION");
        comanda.notificarListo();

        // --- Procesar pago ---
        System.out.println("\n--- Venta ---");
        pedido.cambiarEstado("CERRADO");
        Venta venta = cajero.procesarPago(pedido, "EFECTIVO");
        venta.setId(301);
        venta.setNumeroFactura("FAC-2024-0301");
        venta.setImpuesto(total * 0.19); // IVA 19%
        venta.aplicarDescuento(5); // 5% de descuento
        System.out.println(venta.generarComprobanteDigital());

        // --- Reporte ---
        System.out.println("\n--- Reporte ---");
        admin.visualizarDashboard();
        Reporte reporte = new Reporte(1, "VENTAS_DIARIAS");
        reporte.exportarPDF();

        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
