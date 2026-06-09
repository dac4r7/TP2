/*
ENUNCIADO

Ejercicio 5

Cree una clase llamada Fecha, que incluya tres variables de instancia: un mes (int), un día (int) y un año (int).
Su clase debe tener un constructor que inicialice las tres variables de instancia, y debe verificar que los valores
que se proporcionan son correctos. Proporcione los métodos get y set para cada variable de instancia.
Proporcione un método mostrarFecha , para Imprimir la fecha en varios formatos, como

     05/21/2010

     Junio 14, 2012

     20 Agosto 11

Usar constructores sobrecargados para crear objetos Fecha inicializados con fechas de los formatos
solicitados para imprimir. En el primer caso, el constructor debe recibir tres valores enteros. 
En el segundo, debe recibir un objeto String y dos valores enteros. 
En el tercero debe recibir un valor entero,string y otro entero. Escriba una aplicación de prueba
 llamada PruebaFecha, que demuestre las capacidades de la clase Fecha.

 */
package Ejer5;

import java.util.Scanner;

/**
 *
 * @author diego
 */
public class PruebaFecha {
    
    public static void main(String[] args) {
        
         Fecha formatosimple,formato1,formato2;  
     int [] fecha = new int[3];
     String messtring; 
     DatosIngreso datos = new DatosIngreso(); //para el ingreso de todos los datos
     
         datos.ingresarDatos(fecha);  
        
          messtring = pasarMesaTexto(fecha[1]);
          
         formatosimple = new Fecha(fecha[0] , fecha[1] , fecha[2]);
         formato1 = new Fecha(messtring , fecha[0] , fecha[2]);
         formato2 = new Fecha(fecha[0] , messtring , fecha[2]);
         
         formatosimple.mostrarFecha(fecha[0] , fecha[1] , fecha[2]);
         formato1.mostrarFecha(messtring, fecha[0] , fecha[2]);
         formato2.mostrarFecha( fecha[0],messtring ,fecha[2]);
     }
    
 
      private static String pasarMesaTexto(int mes){
        String dato="";
        switch(mes){
            case 1: dato= "Enero";
            break;
            case 2: dato= "Febrero";
            break;
            case 3: dato= "Marzo";
            break;
            case 4: dato= "Abril";
            break;
            case 5: dato= "Mayo";
            break;
            case 6: dato= "Junio";
            break;
            case 7: dato= "Julio";
            break;
            case 8: dato= "Agosto";
            break;
            case 9: dato= "Septiembre";
            break;
            case 10: dato= "Octubre";
            break;
            case 11: dato= "Noviembre";
            break;
            case 12: dato= "Diciembre";
            break;
        }
        return dato;
    } 
     
}
    
  
     
     

