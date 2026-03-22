/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author TATIANA
 */
package com.inventario.service;

import com.inventario.dao.InventarioDAO;
import com.inventario.model.Inventario;
import java.util.List;

public class InventarioService {
    private InventarioDAO inventarioDAO = new InventarioDAO();

    public void agregarInventario(Inventario inventario) {
        inventarioDAO.agregarInventario(inventario);
    }

    public List<Inventario> obtenerTodos() {
        return inventarioDAO.obtenerTodos();
    }

    public Inventario obtenerPorId(int id) {
        return inventarioDAO.obtenerPorId(id);
    }

    public void actualizarInventario(int id, Inventario inventario) {
        inventarioDAO.actualizarInventario(id, inventario);
    }

    public void eliminarInventario(int id) {
        inventarioDAO.eliminarInventario(id);
    }
}
