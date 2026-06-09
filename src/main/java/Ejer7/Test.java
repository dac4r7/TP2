/*
Ejercicio 7

Una compañía tiene cuatro vendedores que venden cinco productos distintos.
Al finalizar la jornada laboral, cada vendedor pasa una nota por cada tipo de producto vendido.
Cada nota contiene lo siguiente:

a) El número del vendedor

b) El número del producto

c) El valor total de ese producto vendido en ese día

Así, cada vendedor pasa entre 0 y 5 notas de venta por día.
Suponga que está disponible la información sobre todas las notas del mes pasado. 
Escriba una aplicación que lea toda esta información para las ventas del último mes y
que resuma las ventas totales por vendedor, y por producto. 
Todos los totales deben guardarse en el vector bidimensional ventas.

Después de procesar toda la información del mes pasado, muestre los resultados en formato tabular,
en donde cada columna represente a un vendedor específico y cada fila simboliza un producto.
Saque el total de cada fila para obtener las ventas totales de cada producto durante el último mes.
Calcule el total de cada columna para sacar las ventas totales de cada vendedor durante el último mes.
Su impresión tabular debe incluir estos totales cruzados a la derecha de las filas totalizadas,
y en la parte inferior de las columnas totalizadas.


 */
package Ejer7;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Diego Adrian Cesarin
 */
public class Test {
    static int cantidaddevendedores=4;
    static int cantidaddeproductos=5;
    
    public static void main(String[] args) {
         
    
    int opcion=0;
    boolean opcionvalida = false;
    Scanner numero = new Scanner(System.in);
    Vendedor[] vendedores = new Vendedor[cantidaddevendedores]; //todos los vendedores en un array
    double[][] ventas = new double[cantidaddeproductos][cantidaddevendedores];//todas las ventas
    
      do{
         opcion= menu();
          if( opcion >= 1 && opcion < 4)
          { opcionvalida=true;
          }else{
              System.out.println("Ingrese Una opcion Valida ");
          }
          if(opcionvalida){
          procesarOpcion( opcion , vendedores,ventas );
          opcionvalida=false;}
      }while(opcion >= 0 && opcion !=3 );   
    
      
    }
    
    
    public static int menu(){    
          Scanner cantidad = new Scanner(System.in);
          int opcion=0;      
          System.out.println("---------------RESUMEN---DE---VENTAS----------------");  
          System.out.println("1.Cargar datos de Ventas Mensuales");
          System.out.println("2.Mostrar datos Ventas por Vendedores y por Producto");
          System.out.println("3.Salir");
          try{
             opcion = cantidad.nextInt(); 
             return opcion;
          }catch( Exception e){
              System.out.println("La opcion ingresada debe ser un numero");            
          }
           return opcion;
    }
    
    public static void procesarOpcion(int opcion , Vendedor[] listavendedores, double[][] ventas){
        switch(opcion){
            case 1: cargarDatos(listavendedores); //agregamos los vendedores harcodeados a la lista
                break;
            case 2: 
                calcularTotales( listavendedores,  ventas);//rellenamos y mostramos el array bidimencional con las ventas
                break;
            case 3:System.out.println("Saliendo del programa..");          
        }
    }
    
    public static void cargarDatos(Vendedor[] vendedores){//carga todos los datos de los vendedores
        int diasdelasemana = 7;
        int semanasenunmes = 4;
        int nump;
        //creamos los vendedores
        vendedores[0] = new Vendedor(100);
        vendedores[1] = new Vendedor(101);
        vendedores[2] = new Vendedor(103);
        vendedores[3] = new Vendedor(104);
   
        //agregamos los productos
        
    //para cada vendedor cargamos aleatoriamente los productos(aleatoriamente la cantidad) por dia de la semana durante 4 semanas
        for(int s = 0 ; s < semanasenunmes ; s++){ 
         for(int d= 0 ; d < diasdelasemana; d++){
          for(int i = 0 ; i < vendedores.length; i ++ ){                 
            for(int p = 0 ; p < 5; p++ ){     
              // se alguno de los 5 productos aleatoreamente una cantidad aleatoria desde 1 a 15
                vendedores[i].agregarProducto((int)(Math.random()*cantidaddeproductos),(int)(Math.random()*15 +1) );}           
           } 
         }
    }}
    
    public static void calcularTotales(Vendedor[] vendedores, double[][] ventastotales){
         int numvendedor= 0 ;//auxiliar para conocer el vendedor actual
         int cantidadtotalporproducto=0; //la suma de todos los totalesdeproductos
         int totaldeproductos=0;//la suma de todas las filas de cada producto
         int indexprecio=0;
         double[] totalporvendedor = new double[vendedores.length+1];
        
         String fila="";
         StringBuilder builder = new StringBuilder();//utilidad formar una sola cadena de varios strings
      
        cargarVector( vendedores, ventastotales );
        
         imprimirTitulo(vendedores);                
   
        //se genera un StringBuilder para cada fila de cada producto y se imprime por pantalla   
       for( int p = 0 ; p < cantidaddeproductos ; p++ ){  
        for(int s = 0 ; s < vendedores.length ; s++ ){   
          fila =  String.valueOf(ventastotales[p][s] ) ;       
          builder.append(fila +"       " );  //se inserta a la cadena el nuevo dato para cada vendedor           
          
          //se calcula la cantidad total vendida por producto para todos los vendedores columna Cant Vend.
          cantidadtotalporproducto += vendedores[s].getProductosvendidos()[p].getCantidadvendida();                         
         
          totalporvendedor[s] +=  ventastotales[p][s];//sumas parciales del total por vendedor para enviarlo a imprimirTotales
          }  
         //se imprime la fila
         System.out.println("Producto "+ indexprecio +"       " + builder.toString()+"   " + cantidadtotalporproducto+ "      "+
                             vendedores[0].getProductosvendidos()[indexprecio].getPrecio()  );  
          
           indexprecio++;//para obtener cada precio de cada producto actual 
                     
            totaldeproductos += cantidadtotalporproducto ;//suma parcial de la cantidad total de productos de todos los vendedores            
              
            builder.setLength(0); // se borra el contenido del stringbuilder
            cantidadtotalporproducto= 0;  // se reinicia la cantidadtotal de producto para la proxima suma          
         }
            
       //se imprime la linea de los totales
       imprimirTotales(totalporvendedor, totaldeproductos);
             
       }
    
    public static void imprimirTitulo(Vendedor[] vendedores){
        //titulo superior de la tabla
        System.out.println("TOTAL--DE--VENTAS------------------------");
        System.out.println("\nVENDEDORES  " + " Vendedor "+ vendedores[0].getNumerodevendedor() +
                            "  Vendedor "+ vendedores[1].getNumerodevendedor() + 
                            "  Vendedor "+vendedores[2].getNumerodevendedor() +
                            "  Vendedor "+ vendedores[3].getNumerodevendedor() + "  Cant. Vend." + "  Precio "+"  Total" ); 
    }
    
    public static void imprimirTotales(double[] totalporvendedor, int totaldeproductos){
         String fila="";
         StringBuilder builder = new StringBuilder();//utilidad formar una sola cadena de varios strings
      for(int x = 0 ; x < cantidaddevendedores ; x ++){
           totalporvendedor[totalporvendedor.length-1] +=totalporvendedor[x];
          fila = String.join(" ", String.valueOf(totalporvendedor[x]+"     ")) ;
          builder.append(fila);       
        }
   System.out.println("Ventas Totales    " + builder.toString() + "        " +totaldeproductos +"            " +
                      totalporvendedor[totalporvendedor.length-1]);    
    }
       
 public static void cargarVector( Vendedor[] vendedores, double[][] ventastotales){      
    //en este for se carga todo el vector bidimensional con las ventas de cada vendedor
  for(int v = 0 ; v < vendedores.length ; v++ ){
   for(int c = 0 ; c < vendedores[v].getCantidaddeproductos() ; c++){
    try{ 
       ventastotales[c][v] = vendedores[v].getProductosvendidos()[c].getCantidadvendida()* vendedores[v].getProductosvendidos()[c].getPrecio();
        }catch(NullPointerException e){
              System.out.println("No existe el numero de producto" + c);
           }
       }         
     }        
    }
    
}//fin de la clase Test
