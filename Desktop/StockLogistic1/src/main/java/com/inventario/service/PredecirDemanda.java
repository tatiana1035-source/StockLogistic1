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

public class PredecirDemanda {
    private ProductoDAO productoDAO;

    public PredecirDemanda() {
        this.productoDAO = new ProductoDAO();
    }

    public int predecir() {
        List<Producto> historial = productoDAO.obtenerTodos();
        // Ejemplo: demanda proyectada = stock total * 2
        int totalStock = historial.stream().mapToInt(Producto::getCantidad).sum();
        return totalStock * 2;
    }
}

