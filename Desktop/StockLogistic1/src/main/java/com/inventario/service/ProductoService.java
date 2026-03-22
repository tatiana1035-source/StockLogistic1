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
import java.util.List;

public class ProductoService {
    private ProductoDAO productoDAO = new ProductoDAO();

    public void agregarProducto(Producto producto) {
        productoDAO.agregarProducto(producto);
    }

    public List<Producto> obtenerTodos() {
        return productoDAO.obtenerTodos();
    }

    public Producto obtenerPorId(int id) {
        return productoDAO.obtenerPorId(id);
    }

    public void actualizarProducto(int id, Producto producto) {
        productoDAO.actualizarProducto(id, producto);
    }

    public void eliminarProducto(int id) {
        productoDAO.eliminarProducto(id);
    }
}

