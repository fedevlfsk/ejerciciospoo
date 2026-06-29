/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciospoo;

/**
 *
 * @author feder
 */

// Declaramos la clase padre y sus variables 
public class Producto {
    public int id;
    public String nombre;
    public double precio;

// Constructor
public Producto(int id, String nombre, double precio){
    this.id = id;
    this.nombre = nombre;
    this.precio = precio;
}

// Metodo mostrarInfo abstracto 
public void mostrarInfo(){
    System.out.println("ID: " + id);
    System.out.println("nombre: " + nombre);
    System.out.println("precio: " + precio);
}

// Getters (acceder a datos private)

public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

// Setters (cambiar valores de datos private)

public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // Hacemos override a toString para que JAVA no nos dé datos incorrectos o que no nos interesan
    @Override
    public String toString() {
        return "Producto {id=" + id + ", nombre='" + nombre + ", precio=" + precio + '}';
    }

    // Si no hacemos Override a equals dicha funcion no funcionará porque el metodo comparará 
    // no solo si son el mismo tipo de dato y valor sino si ocupan el mismo espacio en la memoria
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Producto otro = (Producto) obj;

        return id == otro.id &&
                precio == otro.precio &&
                nombre.equals(otro.nombre);
    }
}
