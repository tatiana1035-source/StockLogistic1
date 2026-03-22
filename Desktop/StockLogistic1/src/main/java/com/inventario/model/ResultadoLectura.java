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

public class ResultadoLectura {
    private int id;
    private String codigoLeido;
    private boolean valido;
    private LocalDateTime fechaHora;
    
// Constructor vacío
public ResultadoLectura(){}

// Constructor con parámetros
public ResultadoLectura(int id, String codigoLeido, boolean valido, LocalDateTime fechaHora){
    this.id = id;
    this.codigoLeido = codigoLeido;
    this.valido = valido;
    this.fechaHora = fechaHora;
   }

// Getters y Setters

    public int getIdResultadoLectura() {
        return id;
    }

    public void setIdResultadoLectura(int idResultadoLectura) {
        this.id= idResultadoLectura;
    }

    public String getCodigoLeido() {
        return codigoLeido;
    }

    public void setCodigoLeido(String codigoLeido) {
        this.codigoLeido = codigoLeido;
    }

    public boolean isValido() {
        return valido;
    }

    public void setValido(boolean valido) {
        this.valido = valido;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }
    
    // Método opcional para mostrar el resultado
    @Override
    public String toString() {
        return "ResultadoLectura [id=" + id +
           ", codigo=" + codigoLeido +
           ", valido=" + valido +
           ", fechaHora=" + fechaHora + "]";
    }
}
