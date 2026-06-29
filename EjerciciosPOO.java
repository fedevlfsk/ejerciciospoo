/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciospoo;

/**
 *
 * @author feder
 */
public class EjerciciosPOO {

    public static void main(String[] args) {
        
        // Creamos dos objetos de las dos clases hijas de Producto
        ProductoAlimenticio alfajor = new ProductoAlimenticio(
        1, "alfajor", 1400, "02/12/2002", 400);
        
        ProductoElectronico SuperNintendo = new ProductoElectronico(
        20, "SNES", 99999, "Nintendo", 12);
        
        // Llamamos el metodo mostrarInfo para cada uno de esos objetos
        alfajor.mostrarInfo();
        System.out.println();
        SuperNintendo.mostrarInfo();
    }
}
