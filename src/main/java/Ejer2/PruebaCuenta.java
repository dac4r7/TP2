/*
ENUNCIADO

Ejercicio 2

Realizar una aplicación sencilla para simular una cuenta bancaria (caja de ahorro).
Una cuenta bancaria vista como un objeto tiene, por una parte, atributos que definen su estado,
como Tipo de interés y Saldo, y por otra, operaciones que definen su comportamiento,
como Establecer tipo de interés, Ingresar dinero, Retirar dinero, Saldo actual o Abonar intereses.
Asegúrese que el monto a retirar no exceda el saldo de Cuenta. Si lo hace,
el saldo debe permanecer sin cambio y el método debe imprimir un mensaje que indique
" El monto a retirar excede el saldo de la cuenta.” Realice la clase PruebaCuenta
para probar los diferentes métodos.



 */
package Ejer2;

import java.util.Scanner;

/**
 *
 * @author Diego Adrian Cesarin
 */
public class PruebaCuenta {
    
    public static void main(String[] args) {
        
        int opcion = 0;
         Scanner ingreso = new Scanner(System.in);
        CajadeAhorro ca = new CajadeAhorro(20000 , 0);
        
        while(opcion >= 0){
        
        opcion = menu(opcion);
        
         switch(opcion){
        
            case 1: System.out.println("Su saldo es : " +ca.saldoActual());  
            break;
            case 2:
                System.out.print("Ingrese un monto : ");
                ca.ingresar( ingreso.nextInt() );
                break;
            case 3:
               System.out.print("Ingrese una cantidad : ");
                ca.retirar( ingreso.nextInt() );
                break;
            case 4:
                System.out.print("Ingrese una cantidad : ");
                ca.abonarInteres( ingreso.nextInt() );
                break;
            case 5: opcion= -1;   
            default:
    }
        }
        
    }
    
    public static int menu(int opcion){
        Scanner in = new Scanner(System.in);
              
        System.out.println("***** INGRESE UNA OPCION *****");
        System.out.println("1. Saldo Actual");
        System.out.println("2. Ingresar");
        System.out.println("3. Retirar");
        System.out.println("4. Abonar interes");
        System.out.println("5. Salir");
        System.out.print("opcion --->");
       return in.nextInt();           
    }
  
    
}
