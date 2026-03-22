/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author TATIANA
 */
package com.inventario.service;

public class NotificacionService {

    public void enviarCorreo(String destinatario, String mensaje) {
        // Simulación de envío de correo
        System.out.println("Correo enviado a " + destinatario + ": " + mensaje);
    }

    public void enviarPush(String dispositivo, String mensaje) {
        // Simulación de notificación push
        System.out.println("Notificación push enviada a " + dispositivo + ": " + mensaje);
    }
}
