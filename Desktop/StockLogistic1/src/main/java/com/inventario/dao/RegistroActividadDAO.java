/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.dao;

import com.inventario.model.RegistroActividad;
import com.inventario.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistroActividadDAO {

    // Constantes SQL
    private static final String INSERT_SQL = "INSERT INTO registro_actividad(usuario_id, accion, fecha) VALUES (?, ?, ?)";
    private static final String SELECT_ALL_SQL = "SELECT * FROM registro_actividad";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM registro_actividad WHERE id=?";
    private static final String UPDATE_SQL = "UPDATE registro_actividad SET usuario_id=?, accion=?, fecha=? WHERE id=?";
    private static final String DELETE_SQL = "DELETE FROM registro_actividad WHERE id=?";
    
    // CREATE
    public void agregarRegistro(RegistroActividad registro) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setInt(1, registro.getUsuarioId());
            ps.setString(2, registro.getAccion());
            ps.setTimestamp(3, Timestamp.valueOf(registro.getFecha()));
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al agregar registro: " + e.getMessage());
        }
    }

    // READ - listar todos
    public List<RegistroActividad> listarRegistros() {
        List<RegistroActividad> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(SELECT_ALL_SQL)) {
            while (rs.next()) {
                RegistroActividad r = new RegistroActividad(
                    rs.getInt("id"),
                    rs.getInt("usuario_id"),
                    rs.getString("accion"),
                    rs.getTimestamp("fecha").toLocalDateTime()
        );
                lista.add(r);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar registros: " + e.getMessage());
        }
        return lista;
    }

    // READ - consultar por ID
    public RegistroActividad consultarPorId(int id) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID_SQL)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new RegistroActividad(
                        rs.getInt("id"),
                        rs.getInt("usuario_id"),
                        rs.getString("accion"),
                    rs.getTimestamp("fecha").toLocalDateTime()
               );
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar registro: " + e.getMessage());
        }
        return null;
    }

    // UPDATE
    public void actualizarRegistro(int id, RegistroActividad registro) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
            ps.setInt(1, registro.getUsuarioId());
            ps.setString(2, registro.getAccion());
            ps.setTimestamp(3, Timestamp.valueOf(registro.getFecha()));
            ps.setInt(4, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al actualizar registro: " + e.getMessage());
        }
    }

    // DELETE
    public void eliminarRegistro(int id) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar registro: " + e.getMessage());
        }
    }

    // Métodos adicionales
    public List<RegistroActividad> obtenerTodos() {
        return listarRegistros(); // 
    }

    public RegistroActividad obtenerPorId(int id) {
        return consultarPorId(id); //
    }

    public void guardarLista(List<RegistroActividad> registros) {
        for (RegistroActividad r : registros) {
            agregarRegistro(r);
        }
    }
}
