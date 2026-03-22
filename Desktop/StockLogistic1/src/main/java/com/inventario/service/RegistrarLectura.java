/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.servicio;

import com.inventario.dao.ProductoDAO;
import com.inventario.model.Producto;

public class RegistrarLectura {
    private ProductoDAO productoDAO;
    
    public RegistrarLectura() {
        this.productoDAO = new ProductoDAO();
    }
    
    public void registrar(String codigo) {
        try {
            int id = Integer.parseInt(codigo);
            Producto producto = productoDAO.obtenerPorId(id);
            if (producto != null) {
                System.out.println("Lectura registrada: " + producto.getNombre());
            } else {
                System.out.println("Código inválido, no se pudo registrar.");
            }
        } catch (NumberFormatException e) {
            System.out.println("El código no es numérico, no se pudo registrar.");
        }
    }
}
