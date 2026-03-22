/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.model;
import java.time.LocalDateTime;

public class RegistroActividad {
    private int id;
    private int usuarioId;       
    private String accion;
    private LocalDateTime fecha;

    // Constructor vacío
    public RegistroActividad() {}

    // Constructor con parámetros
    public RegistroActividad(int id, int usuarioId, String accion, LocalDateTime fecha) {
        this.id = id;
        this.usuarioId = usuarioId; 
        this.accion = accion;
        this.fecha = fecha;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getUsuarioId() {    
        return usuarioId;
    }
    public void setUsuarioId(int usuarioId) {  
        this.usuarioId = usuarioId;
    }
    public String getAccion() {
        return accion;
    }
    public void setAccion(String accion) {
        this.accion = accion;
    }
    public LocalDateTime getFecha() {
        return fecha;
    }
    public void setFecha(LocalDateTime fecha) {  
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "[" + fecha + "] Usuario: " + usuarioId + " realizó: " + accion;
    }
}