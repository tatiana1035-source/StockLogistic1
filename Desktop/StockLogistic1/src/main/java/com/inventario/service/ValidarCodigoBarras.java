/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.service;
import com.inventario.dao.ProductoDAO;   
import com.inventario.model.Producto;     

public class ValidarCodigoBarras {
    private ProductoDAO productoDAO;

    public ValidarCodigoBarras() {
        this.productoDAO = new ProductoDAO();
    }

    public boolean validar(String codigo) {
        try {
            int id = Integer.parseInt(codigo);
            Producto producto = productoDAO.obtenerPorId(id);
            return producto != null;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}