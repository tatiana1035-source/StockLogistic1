/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.model;

public class Proveedor {
    private int id;
    private String nombre;
    private String nit;
    private String telefono;

// Constructor vacío
public Proveedor(){}

// Constructor con parámetros
public Proveedor(int id, String nombre, String nit, String telefono){
    this.id = id;
    this.nombre = nombre;
    this.nit = nit;
    this.telefono = telefono;
}

// Getters y Setters

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getNit() {
            return nit;
        }

        public void setNit(String nit) {
            this.nit = nit;
        }

        public String getTelefono() {
            return telefono;
        }

        public void setTelefono(String telefono) {
            this.telefono = telefono;
        }
    
    @Override
    public String toString() {
            return "Proveedor [id=" + id +
               ", nombre=" + nombre +
               ", nit=" + nit +
               ", contacto=" + telefono + "]";
    }
}



