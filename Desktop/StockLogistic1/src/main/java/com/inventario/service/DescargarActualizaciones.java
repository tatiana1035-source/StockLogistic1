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

public class DescargarActualizaciones {
    private ProductoDAO productoDAO;

    public DescargarActualizaciones() {
        this.productoDAO = new ProductoDAO();
    }

    public List<Producto> obtenerActualizados() {
        // Aquí deberías implementar la lógica real en el DAO
        // Por ejemplo: productos con fecha_modificacion > última sincronización
        return productoDAO.obtenerActualizados();
    }
}


