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

public class GestionInventarioService {
    private ProductoDAO productoDAO;
    
    public GestionInventarioService() {
        this.productoDAO = new ProductoDAO();
    }

    private boolean stockBajo(Producto p, int umbral) {
        return p.getCantidad() < umbral;
    }

    public void mostrarAlertaStock(int umbral) {
        for (Producto p : productoDAO.obtenerTodos()) {
            if (stockBajo(p, umbral)) {
                System.out.println("Stock bajo en " + p.getNombre() + ": " + p.getCantidad());
            }
        }
    }

    public void sugerirReposicion(int umbral) {
        for (Producto p : productoDAO.obtenerTodos()) {
            if (stockBajo(p, umbral)) {
                System.out.println("Sugerencia: reponer " + p.getNombre());
            }
        }
    }
}


