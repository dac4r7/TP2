/*
Ejercicio 9

Cree una clase llamada Complejo para realizar operaciones aritméticas con números complejos. Estos números tienen la forma

parte Real + parte imaginaria * i

Escriba un programa para probar su clase. Use variables de punto flotante para representar los datos private de la clase.

Proporcione un constructor que permita que un objeto de esta clase se inicialice al declararse.
Proporcione un constructor sin argumentos con valores predeterminados, en caso de que no se proporcionen inicializadores.
Ofrezca métodos public que realicen las siguientes operaciones:

a) Sumar dos números Complejos: las partes reales se suman entre sí y las partes imaginarias también.

b) Restar dos números Complejos: la parte real del operando derecho se resta de la parte real del operando izquierdo,
y la parte imaginaria del operando derecho se resta de la parte imaginaria del operando izquierdo.

c) Imprimir números Complejos en la forma (parte Real, parte imaginaria) .


 */
package Ejer9;

/**
 *
 * @author Diego Adrian Cesarin
 */
public class Test {
    
    public static void main(String[] args) {
        
        Complejo n1 = new Complejo(2,5);
        Complejo n2 = new Complejo(4,2);
        Complejo n3 = new Complejo(7,6);
        Complejo n4 = new Complejo(1,2);
        Complejo r1 = new Complejo();
        Complejo r2 = new Complejo();
                
        r1 = sumarComplejo(n1,n2);
        r2 = restarComplejo(n3, n4);
        
        System.out.println("Suma de complejos");
        System.out.println( n1.imprimirNumero()+" + "+n2.imprimirNumero()+" = "+ r1.imprimirNumero());
        System.out.println("Resta de complejos");
        System.out.println( n3.imprimirNumero()+" - "+n4.imprimirNumero()+" = "+ r2.imprimirNumero());
          
    }
    
       public static Complejo sumarComplejo(Complejo n1 , Complejo n2){
        Complejo resultado = new Complejo();
        resultado.setReal(n1.getReal() + n2.getReal());
        resultado.setImaginaria(n1.getImaginaria()+ n2.getImaginaria());
        
        return resultado;
    }
    
      public static Complejo restarComplejo(Complejo n1 , Complejo n2){
        Complejo resultado = new Complejo();
        resultado.setReal(n1.getReal() - n2.getReal());
        resultado.setImaginaria(n1.getImaginaria()- n2.getImaginaria());
        
        return resultado;
    }
    
    
}
