/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author TATIANA
 */
package com.inventario.service;

import com.inventario.dao.ProveedorDAO;
import com.inventario.model.Proveedor;
import java.util.List;

public class ProveedorService {
    private ProveedorDAO proveedorDAO = new ProveedorDAO();

    public void agregarProveedor(Proveedor proveedor) {
        proveedorDAO.agregarProveedor(proveedor);
    }

    public List<Proveedor> obtenerTodos() {
        return proveedorDAO.obtenerTodos();
    }

    public Proveedor obtenerPorId(int id) {
        return proveedorDAO.obtenerPorId(id);
    }

    public void actualizarProveedor(int id, Proveedor proveedor) {
        proveedorDAO.actualizarProveedor(id, proveedor);
    }

    public void eliminarProveedor(int id) {
        proveedorDAO.eliminarProveedor(id);
    }
}

