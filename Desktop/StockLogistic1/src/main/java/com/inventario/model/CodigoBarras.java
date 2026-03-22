/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.model;

public class CodigoBarras {
    private int idCodigoBarras;
    private String nombre;
    private int cantidad;
    private String codigoBarras;
 
// Constructor vacío
    public CodigoBarras(){}
    
// Constructor con parámetros
    public CodigoBarras(int idCodigoBarras,String nombre, int cantidad, String codigoBarras){
        this.idCodigoBarras = idCodigoBarras;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.codigoBarras = codigoBarras;
    }
// Getters y Setters

    public int getIdCodigoBarras() {
        return idCodigoBarras;
    }

    public void setIdCodigoBarras(int idCodigoBarras) {
        this.idCodigoBarras = idCodigoBarras;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }
 @Override
    public String toString() {
        return "CodigoBarras{" +
                "idCodigoBarras=" + idCodigoBarras +
                ", nombre='" + nombre + '\'' +
                ", cantidad=" + cantidad +
                ", codigoBarras='" + codigoBarras + '\'' +
                '}';
    }
}
