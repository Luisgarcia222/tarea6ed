/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea6edclase;

/**
 *
 * @author Luis Guijarro
 */
public class Tarea6EDClase {
    public void aplicarDescuento(double precioProducto, int numProductos){     double total;
    if(numProductos>3)
        precioProducto-=DESCUENTO_FIJO;
            if (numProductos!=0){
            total = precioProducto*DESCUENTO_MAYOR;
            mostrarResultado(total);
        }else {
            total = precioProducto*DESCUENTO_MENOR;
            mostrarResultado(total);
        }   

    }
    private static final double DESCUENTO_MENOR = 0.95;
    private static final double DESCUENTO_MAYOR = 0.8;
    private static final int DESCUENTO_FIJO = 5;

    private void mostrarResultado(double total) {
        System.out.println("El total a pagar es:"+total);
        System.out.println("Enviado");
    }

    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Tarea6EDClase miCarrito = new Tarea6EDClase();

    miCarrito.aplicarDescuento(100, 5);
    }
    
}
