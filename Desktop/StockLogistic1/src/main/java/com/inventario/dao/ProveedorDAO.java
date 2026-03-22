/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.dao;

import com.inventario.model.Proveedor;
import com.inventario.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAO {

    // Constantes SQL
    private static final String INSERT_SQL = "INSERT INTO proveedor(nombre, nit, telefono) VALUES (?, ?, ?)";
    private static final String SELECT_ALL_SQL = "SELECT * FROM proveedor";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM proveedor WHERE id=?";
    private static final String UPDATE_SQL = "UPDATE proveedor SET nombre=?, nit=?, telefono=? WHERE id=?";
    private static final String DELETE_SQL = "DELETE FROM proveedor WHERE id=?";
    
    // CREATE
    public void agregarProveedor(Proveedor proveedor) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setString(1, proveedor.getNombre());
            ps.setString(2, proveedor.getNit());
            ps.setString(3, proveedor.getTelefono());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al agregar proveedor: " + e.getMessage());
        }
    }

    // READ - listar todos
    public List<Proveedor> listarProveedores() {
        List<Proveedor> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(SELECT_ALL_SQL)) {
            while (rs.next()) {
                Proveedor p = new Proveedor(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("nit"),
                        rs.getString("telefono")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar proveedores: " + e.getMessage());
        }
        return lista;
    }

    // READ - consultar por ID
    public Proveedor consultarPorId(int id) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID_SQL)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Proveedor(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("nit"),
                        rs.getString("telefono")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar proveedor: " + e.getMessage());
        }
        return null;
    }

    // UPDATE
    public void actualizarProveedor(int id, Proveedor proveedor) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
            ps.setString(1, proveedor.getNombre());
            ps.setString(2, proveedor.getNit());
            ps.setString(3, proveedor.getTelefono());
            ps.setInt(4, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al actualizar proveedor: " + e.getMessage());
        }
    }

    // DELETE
    public void eliminarProveedor(int id) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar proveedor: " + e.getMessage());
        }
    }

    // Métodos adicionales
    public List<Proveedor> obtenerTodos() {
        return listarProveedores();
    }

    public Proveedor obtenerPorId(int id) {
        return consultarPorId(id);
    }

    public void guardarLista(List<Proveedor> proveedores) {
        for (Proveedor p : proveedores) {
            agregarProveedor(p);
        }
    }
}
