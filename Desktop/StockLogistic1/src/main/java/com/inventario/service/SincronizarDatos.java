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

public class SincronizarDatos {

    private ProductoDAO productoDAO;

    public SincronizarDatos() {
        this.productoDAO = new ProductoDAO();
    }

    public void sincronizar(List<Producto> productosLocales) {
        // Lógica para comparar datos locales vs nube
        List<Producto> actualizados = productoDAO.obtenerActualizados();
        // Aquí podrías implementar merge o actualización
        System.out.println("Sincronización completada con " + actualizados.size() + " registros.");
    }
}
