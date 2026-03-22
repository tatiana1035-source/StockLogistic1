/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */

package com.inventario.service;

public class AutenticacionService {

    public boolean login(String usuario, String clave) {
        // Lógica de autenticación (ejemplo simple)
        return "admin".equals(usuario) && "1234".equals(clave);
    }

    public void logout() {
        System.out.println("Sesión cerrada correctamente.");
    }
}
