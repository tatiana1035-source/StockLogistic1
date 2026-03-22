/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author TATIANA
 */
package com.inventario.servicio;

import java.util.List;
import com.inventario.model.Producto;
import com.inventario.dao.ProductoDAO;

public class GeneradorInforme {
    private ProductoDAO productoDAO;
    
    public GeneradorInforme() {
        this.productoDAO = new ProductoDAO();
    }
    
    public void generar() {
        List<Producto> productos = productoDAO.obtenerTodos();
        System.out.println("=== Informe de Productos ===");
        for (Producto p : productos) {
            System.out.println("ID: " + p.getId() + " | Nombre: " + p.getNombre() + " | Cantidad: " + p.getCantidad());
        }
    }
}

