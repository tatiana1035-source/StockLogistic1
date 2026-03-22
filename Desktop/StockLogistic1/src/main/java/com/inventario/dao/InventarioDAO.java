/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.dao;

import com.inventario.model.Inventario;
import com.inventario.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InventarioDAO {
    
    // Constantes SQL 
    private static final String INSERT_SQL = "INSERT INTO inventario(producto_id, cantidad) VALUES (?, ?)";
    private static final String SELECT_ALL_SQL = "SELECT * FROM inventario";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM inventario WHERE id=?";
    private static final String UPDATE_SQL = "UPDATE inventario SET producto_id=?, cantidad=? WHERE id=?";
    private static final String DELETE_SQL = "DELETE FROM inventario WHERE id=?";

    // CREATE
    public void agregarInventario(Inventario inventario) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setInt(1, inventario.getProductoId());
            ps.setInt(2, inventario.getCantidad());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al agregar inventario: " + e.getMessage());
        }
    }

    // READ - listar todos
    public List<Inventario> listarInventarios() {
        List<Inventario> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(SELECT_ALL_SQL)) {
            while (rs.next()) {
                Inventario inv = new Inventario(
                        rs.getInt("id"),
                        rs.getInt("producto_id"),
                        rs.getInt("cantidad")
                );
                lista.add(inv);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar inventarios: " + e.getMessage());
        }
        return lista;
    }

    // READ - consultar por ID
    public Inventario consultarPorId(int id) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID_SQL)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Inventario(
                        rs.getInt("id"),
                        rs.getInt("producto_id"),
                        rs.getInt("cantidad")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar inventario: " + e.getMessage());
        }
        return null;
    }

    // UPDATE
    public void actualizarInventario(int id, Inventario inventario) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
            ps.setInt(1, inventario.getProductoId());
            ps.setInt(2, inventario.getCantidad());
            ps.setInt(3, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al actualizar inventario: " + e.getMessage());
        }
    }

    // DELETE
    public void eliminarInventario(int id) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar inventario: " + e.getMessage());
        }
    }

    // Métodos adicionales
    public List<Inventario> obtenerTodos() {
        return listarInventarios(); // 
    }

    public Inventario obtenerPorId(int id) {
        return consultarPorId(id); // 
    }

    public void guardarLista(List<Inventario> inventarios) {
        for (Inventario inv : inventarios) {
            agregarInventario(inv);
        }
    }
}
