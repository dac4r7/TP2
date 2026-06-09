/*
ENUNCIADO

Ejercicio 4

Cree una clase llamada Rectángulo con los atributos longitud y anchura, 
cada uno con un valor predeterminado de 1. Debe tener métodos para calcular 
el perímetro y el área del rectángulo. Debe tener métodos get y set para 
longitud y anchura. Los métodos set deben verificar que longitud y anchura 
sean números de punto flotante mayores de 0.0, y menores de 20.0. 
Escriba un programa para probar la clase Rectángulo y cada uno de sus métodos.

 */
package Ejer4;

import java.util.Scanner;

/**
 *
 * @author Diego A. Cesarin
 */
public class Test {
    public static void main(String[] args) {
        
        float longitud, anchura;
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese un valor para la longitud del rectangulo -> ");
        longitud = sc.nextInt();
        System.out.print("\nIngrese un valor para la anchura del rectangulo -> ");
        anchura = sc.nextInt();
        Rectangulo rec = new Rectangulo(longitud , anchura);
        
        System.out.print("\nLongitud : " + rec.getLongitud() + " Anchura : " + rec.getAnchura());
        System.out.print("\nEl perimetro del Rectangulo es ->");
        System.out.print(" " + rec.perimetro());
        System.out.print("\nEl area del Rectangulo es -> ");
        System.out.print(" "+ rec.area() );
    }
}
