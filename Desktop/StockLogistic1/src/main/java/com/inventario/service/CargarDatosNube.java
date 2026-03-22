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

public class CargarDatosNube {
    private ProductoDAO productoDAO;

    // Constructor: inicializa el DAO
    public CargarDatosNube() {
        this.productoDAO = new ProductoDAO();
    }

    /**
     * Método para cargar todos los productos desde la nube
     * @return Lista de productos
     */
    public List<Producto> cargarProductos() {
        return productoDAO.obtenerTodos();
    }

    /**
     * Método para cargar un producto específico por ID
     * @param id identificador del producto
     * @return Producto encontrado o null
     */
    public Producto cargarProductoPorId(int id) {
        return productoDAO.obtenerPorId(id);
    }

    /**
     * Método para sincronizar datos locales con la nube
     */
    public void sincronizarDatos(List<Producto> productosLocales) {
        productoDAO.guardarLista(productosLocales);
    }
}
