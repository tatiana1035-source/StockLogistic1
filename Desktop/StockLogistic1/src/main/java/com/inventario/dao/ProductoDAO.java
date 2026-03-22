/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.dao;

import com.inventario.model.Producto;
import com.inventario.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    // Constantes SQL
    private static final String INSERT_SQL = "INSERT INTO producto(nombre, categoria, precio, cantidad, stock_minimo, fecha_registro, usuario_responsable) VALUES (?, ?, ?, ?, ?, ?, ?)";
    private static final String SELECT_ALL_SQL = "SELECT * FROM producto";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM producto WHERE id=?";
    private static final String UPDATE_SQL = "UPDATE producto SET nombre=?, categoria=?, precio=?, cantidad=?, stock_minimo=?, fecha_registro=?, usuario_responsable=? WHERE id=?";
    private static final String DELETE_SQL = "DELETE FROM producto WHERE id=?";

    // CREATE
    public void agregarProducto(Producto producto) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getCategoria());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getCantidad());
            ps.setInt(5, producto.getStockMinimo());
            ps.setDate(6, Date.valueOf(producto.getFechaRegistro()));
            ps.setString(7, producto.getUsuarioResponsable());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al agregar producto: " + e.getMessage());
        }
    }

    // READ - listar todos
    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(SELECT_ALL_SQL)) {
            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("categoria"),
                        rs.getDouble("precio"),
                        rs.getInt("cantidad"),
                        rs.getInt("stock_minimo"),
                        rs.getDate("fecha_registro").toLocalDate(),
                        rs.getString("usuario_responsable")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar productos: " + e.getMessage());
        }
        return lista;
    }

    // READ - consultar por ID
    public Producto consultarPorId(int id) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID_SQL)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("categoria"),
                        rs.getDouble("precio"),
                        rs.getInt("cantidad"),
                        rs.getInt("stock_minimo"),
                        rs.getDate("fecha_registro").toLocalDate(),
                        rs.getString("usuario_responsable")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar producto: " + e.getMessage());
        }
        return null;
    }

    // UPDATE
    public void actualizarProducto(int id, Producto producto) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getCategoria());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getCantidad());
            ps.setInt(5, producto.getStockMinimo());
            ps.setDate(6, Date.valueOf(producto.getFechaRegistro()));
            ps.setString(7, producto.getUsuarioResponsable());
            ps.setInt(8, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al actualizar producto: " + e.getMessage());
        }
    }

    // DELETE
    public void eliminarProducto(int id) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar producto: " + e.getMessage());
        }
    }

    // Métodos adicionales
    public List<Producto> obtenerTodos() {
        return listarProductos(); // 
    }

    public Producto obtenerPorId(int id) {
        return consultarPorId(id); // 
    }

    public void guardarLista(List<Producto> productos) {
        for (Producto p : productos) {
            agregarProducto(p);
        }
    }

    public List<Producto> obtenerActualizados() {
        return listarProductos();
    }
}

