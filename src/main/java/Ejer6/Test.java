/*
ENUNCIADO

Ejercicio 6

El sector de ventas online de notebooks Lenovo paga a sus vendedores mediante comisiones.
Los vendedores reciben $2000 por semana, más el 6% de sus ventas brutas durante esa semana.
Por ejemplo, un vendedor que vende $50000 de mercancía en una semana, recibe $2000 más el 6% de $50000,
o un total de $5000. Usted acaba de recibir una lista de los artículos vendidos por cada vendedor.
Los valores de estos artículos son los siguientes:

Articulo                     Valor

     1                              $ 7239.99

     2                             $ 9129.75

     3                             $ 6899.95

     4                            $ 13150.89

Desarrolle una aplicación en JAVA que reciba como entrada los artículos vendidos por un vendedor 
durante cada día de la última semana, y que calcule y muestre los ingresos de ese vendedor. 
No hay límite en cuanto al número de artículos que un representante puede vender.

 */
package Ejer6;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author diego
 */
public class Test {
    
     
     static final int diasdesemana = 7;
     static final int numeroarticulos = 4;
     
    public static void main(String[] args) {
     
      ArrayList<Vendedor> listavendedores = new ArrayList<>();
      int opcion=0;
      boolean opcionvalida=false;
      
     
      do{
         opcion= menu();
          if( opcion >= 1 && opcion < 5)
          { opcionvalida=true;
          }else{
              System.out.println("Ingrese Una opcion Valida ");
          }
          if(opcionvalida ){
          ejecutarOpcion( opcion ,  listavendedores);
          opcionvalida=false;}
      }while(opcion >= 0 && opcion !=4 );   
    
    }
    
    
    
    public static void ejecutarOpcion(int opcion , ArrayList<Vendedor> listavendedores){
        switch(opcion){
            case 1: listavendedores.add(crearVendedor()); //agregamos el vendedor a la lista
                break;
            case 2: 
                for(Vendedor v : listavendedores){  //mostramos vendedores
                     v.mostrarsueldo();
                    }
                break;
            case 3: //Precargamos un vendedor designado con datos 
                int[] lista = new int[]{18,7,12,8};
                ListaArticulos l = new ListaArticulos(lista);
                Vendedor v = new Vendedor("Lisa",l);
                listavendedores.add(v);
                break;
            case 4:System.out.println("Saliendo del programa..");          
        }
    }
    
    public static Vendedor crearVendedor(){
        String nombre;
        Scanner datos = new Scanner(System.in);
        Scanner cantidad = new Scanner(System.in);
        int []suma = new int[numeroarticulos];       
        
        System.out.println("Ingrese un nombre para el Vendedor");
        nombre = datos.nextLine(); 
        for(int i = 0 ; i < diasdesemana ; i++){
      
      System.out.println("Ingrese las cantidades vendidas por el vendedor el dia "+ retornardia(i+1));    
      for(int j = 0 ; j < numeroarticulos ; j++ ){
          System.out.println("Cantidad de ventas para el Articulo : "+ (j+1) );
          System.out.print("Ventas->");
          suma[j] +=  cantidad.nextInt();        
       }
    }
       ListaArticulos lista = new ListaArticulos(suma);
        Vendedor vendedor = new Vendedor(nombre , lista); 
        return vendedor;
    }
    
   public static int menu(){
          Scanner cantidad = new Scanner(System.in);
          int opcion=0;      
          System.out.println("########### INGRESE UNA OPCION ##########");  
          System.out.println("1.Crear Vendedor");
          System.out.println("2.Mostrar Ventas de Vendedores");
          System.out.println("3.Cargar Vendedor asignado");
          System.out.println("4.Salir");
          try{
             opcion = cantidad.nextInt(); 
             return opcion;
          }catch( Exception e){
              System.out.println("La opcion ingresada debe ser un numero");            
          }
           return opcion;
   } 
    
   public static String retornardia(int numero){
       
      String dia = switch(numero){
                    case 1 -> "Lunes";
                    case 2 -> "Martes";
                    case 3 -> "Miercoles";
                    case 4 -> "Jueves";
                    case 5 -> "Viernes";
                    case 6 -> "Sabado";
                    case 7 -> "Domingo";  
                    default -> "";    
       };
              return dia;
   }
    
}
