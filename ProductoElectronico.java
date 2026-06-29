/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciospoo;

/**
 *
 * @author feder
 */
public class ProductoElectronico extends Producto{
    public String marca;
    public int mesesGarantia;
    
    public ProductoElectronico(int id, String nombre, double precio, String marca, int mesesGarantia){
       super(id, nombre, precio);
       this.marca = marca;
       this.mesesGarantia = mesesGarantia;
    }
    
@Override 
public void mostrarInfo(){
    
    super.mostrarInfo();
    
    System.out.println("marca: " + marca);
    System.out.println("meses de garantia: " + mesesGarantia);    
}

@Override
public String toString(){
    return super.toString() + "marca= '" + marca + "'" + "mesesGarantia= " + mesesGarantia;
}
    
}
