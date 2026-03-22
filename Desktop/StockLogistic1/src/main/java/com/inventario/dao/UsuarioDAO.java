/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.dao;
import com.inventario.model.Usuario;
import com.inventario.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    // ✅ INSERT ahora incluye clave
    private static final String INSERT_SQL = "INSERT INTO usuario(nombre, correo, clave, rol) VALUES (?, ?, ?, ?)";
    private static final String SELECT_ALL_SQL = "SELECT * FROM usuario";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM usuario WHERE id=?";
    private static final String UPDATE_SQL = "UPDATE usuario SET nombre=?, correo=?, clave=?, rol=? WHERE id=?";
    private static final String DELETE_SQL = "DELETE FROM usuario WHERE id=?";

    public void agregarUsuario(Usuario usuario) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getClave());   // ✅ agregado
            ps.setString(4, usuario.getRol());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al agregar usuario: " + e.getMessage());
        }
    }

    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(SELECT_ALL_SQL)) {
            while (rs.next()) {
                Usuario u = new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("clave"),   // ✅ correcto
                        rs.getString("rol")
                );
                lista.add(u);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar usuarios: " + e.getMessage());
        }
        return lista;
    }

    public Usuario consultarPorId(int id) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID_SQL)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("clave"),   // ✅ corregido
                        rs.getString("rol")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar usuario: " + e.getMessage());
        }
        return null;
    }

    public void actualizarUsuario(int id, Usuario usuario) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getClave());   // ✅ agregado
            ps.setString(4, usuario.getRol());
            ps.setInt(5, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
        }
    }

    public void eliminarUsuario(int id) {
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
        }
    }

    public List<Usuario> obtenerTodos() {
        return listarUsuarios();
    }
    public Usuario obtenerPorId(int id) {
        return consultarPorId(id);
    }
    public void guardarLista(List<Usuario> usuarios) {
        for (Usuario u : usuarios) {
            agregarUsuario(u);
        }
    }
}