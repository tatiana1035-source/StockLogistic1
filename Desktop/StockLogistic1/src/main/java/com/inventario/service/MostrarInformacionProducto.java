/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.servicio;

import com.inventario.model.Producto;

public class MostrarInformacionProducto {
    public void mostrar(Producto producto) {
        if (producto != null) {
            System.out.println("=== Información del Producto ===");
            System.out.println("ID: " + producto.getId());
            System.out.println("Nombre: " + producto.getNombre());
            System.out.println("Cantidad: " + producto.getCantidad());
        } else {
            System.out.println("Producto no encontrado.");
        }
    }
}

