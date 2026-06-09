/*
ENUNCIADO

Ejercicio 1

Cree una clase llamada Empleado, que incluya tres variables de instancia:
el nombre (String), un apellido (String) y un salario mensual (double). 
Su clase debe tener un constructor que inicialice las tres variables de instancia.
Proporcione los métodos get y set para cada variable de instancia.
Si el salario mensual no es positivo, no establezca su valor. Escriba una aplicación
de prueba llamada PruebaEmpleado, que demuestre las capacidades de la clase Empleado.
Cree dos objetos Empleado y muestre el salario anual de cada objeto.
Después, proporcione a cada Empleado un aumento del 10% y muestre 
el salario anual de cada Empleado otra vez.
 */

package Ejer1;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 *
 * @Diego Adrian Cesarin
 */
public class PruebaEmpleado {

    public static void main(String[] args) {
    
        Scanner cadena = new Scanner(System.in);
        Scanner numero = new Scanner(System.in);
        String nombre , apellido;
        double salario;
        
        System.out.println("Ingrese el nombre de un empleado");
        nombre =  cadena.next();
        System.out.println("Ingrese el apellido del empleado");
        apellido = cadena.next();
        System.out.println("Ingrese el salario mensual del empleado");
        salario = numero.nextInt();
        
        Empleado e1 = new Empleado();
        e1.setNombre(nombre);
        e1.setApellido(apellido);
        e1.setSalario(salario);
        
        System.out.println("Datos del empleado:");
        System.out.println("Nombre : "+ e1.getNombre());
        System.out.println("Apellido : " + e1.getApellido());
        System.out.println("Salario : " + e1.getSalario()); 
        
        System.out.println("Nuevos empleados : ");
        Empleado e2 = new Empleado("Sofia" ,"Aguirre", 120400 );
        Empleado e3 = new Empleado("Claudio" , "Juarez", 150200);
        e2.toString();
        e3.toString();
        
        
        System.out.print(" Salario anual de " + e2.getNombre() + " "+ e2.getApellido()+" ");
        System.out.print(Math.round( e2.mostrarSalarioAnual()));
        System.out.println("");
        System.out.print(" Salario anual de " + e3.getNombre() + " "+ e3.getApellido()+" ");
        System.out.print(Math.round(e3.mostrarSalarioAnual()));
        System.out.println(""); 
        e2.setSalario( e2.getSalario()*1.1);
        e3.setSalario( e3.getSalario()*1.1);
        
        System.out.print(" Salario anual aumentado de " + e2.getNombre() + " "+ e2.getApellido());
        System.out.print(Math.round( e2.mostrarSalarioAnual()));
        System.out.println("");
        System.out.println(" Salario anual aumentado de " + e3.getNombre() + " "+ e3.getApellido());
        System.out.print(Math.round(e3.mostrarSalarioAnual()));
        
}
}
