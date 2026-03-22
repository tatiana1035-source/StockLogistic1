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

public class EscanearCodigoBarras {
    private ProductoDAO productoDAO;

    public EscanearCodigoBarras() {
        this.productoDAO = new ProductoDAO();
    }
    
    public Producto escanear(String codigo) {
        try {
            int id = Integer.parseInt(codigo); 
            return productoDAO.obtenerPorId(id);
        } catch (NumberFormatException e) {
            System.out.println("El código no es numérico, no se pudo escanear.");
            return null;
        }
    }
}
