/*

 */
package Ejer6;

import java.util.ArrayList;

/**
 *
 * @author diego
 */
public class ListaArticulos {
    
    private final int cantidadarticulos = 4;
   
    private double []precioarticulo = new double[cantidadarticulos];//almacena los precios de cada articulo
    private double []ventasemanal = new double[cantidadarticulos]; //cantidad vendido X precio individual
    private int []ventas = new int[cantidadarticulos];             //lista con la cantidad de articulos vendidos
    
    public ListaArticulos(int []ventas ){
        
       this.ventas = ventas;
      precioarticulo[0]= 7239.99;    //carga de los precios de los articulos
      precioarticulo[1]= 9129.75;
      precioarticulo[2]= 6899.95;
      precioarticulo[3]= 13150.89;
      calcularVentas(this.ventas);//calcula sus ventas
    }

   
    private void calcularVentas(int []ventas ){
        int d;
        for( d=0 ; d < ventas.length; d++ ){
          ventasemanal[d] = ventas[d]* precioarticulo[d]; //sutotal de ventas por articulo     
        }
    }

    public int[] getVentas() {
        return ventas;
    }

    public int getCantidadarticulos() {
        return cantidadarticulos;
    }

    public double getPrecioarticulo(int numeroarticulo) {
        return precioarticulo[numeroarticulo];
    }
    
}
