/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciospoo;

/**
 *
 * @author feder
 */
public class ProductoAlimenticio extends Producto {
    private String fechaVencimiento;
    private int calorias;
    
public ProductoAlimenticio(int id, String nombre, double precio, String fechaVencimiento, int calorias) {
    super(id, nombre, precio); 
    this.fechaVencimiento = fechaVencimiento;
    this.calorias = calorias;
    
}

@Override 
public void mostrarInfo(){
    super.mostrarInfo();
    
    System.out.println("fecha/v: " + fechaVencimiento + "calorias: " + calorias);
}

@Override
public String toString(){
    return super.toString() + ", fecha/v= '" + fechaVencimiento + " calorias= " + calorias;
}

}