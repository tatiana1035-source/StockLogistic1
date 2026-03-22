/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.model;

public class DispositivoLectura {
    private int idDispositivoLectura;
    private String tipo;
    private String marca;
    private String puerto;
    private boolean activo;
    
// Constructor vacío
    public DispositivoLectura(){}
    
// Constructor con parámetros
    public DispositivoLectura(int idDispositivoLectura, String tipo, String marca, String puerto, boolean activo){
        this.idDispositivoLectura = idDispositivoLectura;
        this.tipo = tipo;
        this.marca = marca;
        this.puerto = puerto;
        this.activo = activo;
    }
// Getters y Setters

    public int getIdDispositivoLectura() {
        return idDispositivoLectura;
    }

    public void setIdDispositivoLectura(int idDispositivoLectura) {
        this.idDispositivoLectura = idDispositivoLectura;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getPuerto() {
        return puerto;
    }

    public void setPuerto(String puerto) {
        this.puerto = puerto;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "DispositivoLectura{" +
                "idDispositivoLectura=" + idDispositivoLectura +
                ", tipo='" + tipo + '\'' +
                ", marca='" + marca + '\'' +
                ", puerto='" + puerto + '\'' +
                ", activo=" + activo +
                '}';
    }
}
