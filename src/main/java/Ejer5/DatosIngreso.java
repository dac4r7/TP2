/*

 */
package Ejer5;

import java.util.Scanner;

/**
 *
 * @author diego
 */
public class DatosIngreso {
    
    DatosIngreso(){
    
    }
    
    public void ingresarDatos(int []fecha){
         Scanner numero = new Scanner(System.in);         
         int  dia ,  mes , anio;
        System.out.println("INGRESE A CONTINUACION DIA ,MES Y ANIO");
        System.out.println("Ingrese DIA un numero del 1 al 31 a continuacion ");
        dia = numero.nextInt();
        while(!verificarDia(dia)){
        System.out.println("Ingrese el DIA un numero del 1 al 31 a continuacion ");
        dia = numero.nextInt();
        }
        fecha[0] = dia;
        System.out.println("Ingrese el MES un numero del 1 al 12 a continuacion ");
        mes = numero.nextInt();
        while(!verificarMes(mes)){
        System.out.println("Ingrese el MES un numero del 1 al 12 a continuacion ");
        mes = numero.nextInt();
        }   
        fecha[1] = mes;
        System.out.println("Ingrese un anio un numero desde 1970 al 2026 ");
        anio = numero.nextInt();
        while(!verificarAnio(anio)){
        System.out.println("Ingrese un anio un numero desde 1970 al 2026 ");
        anio = numero.nextInt();
        }
        fecha[2] = anio;
     }
    
      private static boolean verificarDia(int dia){
        if(dia >0 && dia < 31){
            return true;
        }        
        return false;
    }
    private static boolean verificarMes(int mes){
        if(mes >0 && mes < 13){
            return true;
        }        
        return false;
    }
     private static boolean verificarAnio(int anio){
        if(anio >1969 && anio < 2027){
            return true;
        }        
        return false;
    }
}
