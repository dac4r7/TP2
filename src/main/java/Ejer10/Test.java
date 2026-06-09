/*
 Ejercicio 10 (Opcional)

Cree una clase llamada Racional para realizar operaciones aritméticas con fracciones.

Escriba un programa para probar su clase. Use variables enteras para representar las
variables de instancia de la clase: el numerador y el denominador. Proporcione un constructor
que permita inicializarse a un objeto de esta clase al ser declarado. 
El constructor debe almacenar la fracción en forma reducida. La fracción 2/4 es equivalente a 
1/2 y debe guardarse en el objeto como 1 en el numerador y 2 en el denominador. Proporcione un 
constructor sin argumentos con valores predeterminados, en caso de que no se proporcionen inicializadores.
Proporcione métodos public que realicen cada una de las siguientes operaciones:

a) Sumar dos números Racional: el resultado de la suma debe almacenarse en forma reducida.
Implemente esto como un método static.

b) Restar dos números Racional: el resultado de la resta debe almacenarse en forma reducida.
Implemente esto como un método static.

c) Multiplicar dos números Racional: el resultado de la multiplicación debe almacenarse en forma reducida.
Implemente esto como un método static .

d) Dividir dos números Racional: el resultado de la división debe almacenarse en forma reducida.
Implemente esto como un método static.

e) Devolver una representación String de un número Racional en la forma a/b,
en donde a es el numerador y b es el denominador.

f) Devolver una representación String de un número Racional en formato de punto flotante.
(Considere proporcionar capacidades de formato, que permitan al usuario de la clase especificar 
el número de dígitos de precisión a la derecha del punto decimal).

 */
package Ejer10;

/**
 *
 * @author Diego A. Cesarin
 */
public class Test {
    
    public static void main(String[] args) {
        
      Racional numero1 = new Racional(2,4);
      Racional numero2 = new Racional(4,5);
      Racional numero3 = new Racional(3,15);
      Racional numero4 = new Racional(32,60);
      Racional numero5 = new Racional(10,0);
      Racional resultado = new Racional();
      
  System.out.println("El numero racional 2/4 equivale a : " + numero1.devolverRacional() + " y tambien a : "+ numero1.devolverFlotante());
    System.out.println("La suma de : " + numero2.devolverRacional()+" +"
                       + " "+numero3.devolverRacional()+" = "+ sumarRacional(numero2,numero3).devolverRacional());    
 resultado = dividirRacional(numero4,numero2);
    System.out.println("La division de : "+ numero4.devolverRacional()+ " entre " + numero2.devolverRacional()+ " = " +
                       resultado.devolverRacional() + " equivale a : " + resultado.devolverFlotante());
    System.out.println("La operacion :" + numero1.devolverRacional() +" * " + numero2.devolverRacional() + " = " +
    multiplicarRacional(numero1,numero2).devolverRacional() + " equivale a : " + multiplicarRacional(numero1,numero2).devolverFlotante() );
 resultado = restarRacional(numero2,numero3);
    System.out.println("La resta entre :" + numero2.devolverRacional() + " - " + numero3.devolverRacional()
                        + " = " + resultado.devolverRacional() + " es equivalente a " + resultado.devolverFlotante() );
    }
      
    static Racional sumarRacional(Racional n1, Racional n2){
        
        Racional resultado = new Racional();
        if(n1.getDenominador() == n2.getDenominador()){
            resultado.setNumerador(n1.getNumerador() + n2.getNumerador());
            resultado.setDenominador(n1.getDenominador());
        }else if(n1.getDenominador() != n2.getDenominador()){
            resultado.setDenominador(n1.getDenominador()*n2.getDenominador());
            resultado.setNumerador(n1.getNumerador()*n2.getDenominador() + n2.getNumerador()*n1.getDenominador() );            
        }
        resultado.expresionReducida();       
        return resultado;
    }
    
    static Racional restarRacional(Racional n1, Racional n2){
        
        Racional resultado = new Racional();
        if(n1.getDenominador()== n2.getDenominador()){
            resultado.setNumerador(n1.getNumerador()-n2.getNumerador());
            resultado.setDenominador(n1.getDenominador());            
        }else {
            resultado.setNumerador(n1.getNumerador()*n2.getDenominador() - n1.getDenominador()*n2.getNumerador());
            resultado.setDenominador(n1.getDenominador()*n2.getDenominador());
            
        }
        resultado.expresionReducida();
        return resultado;
    }
    
    static Racional multiplicarRacional(Racional n1, Racional n2){
        
        Racional resultado = new Racional();
        resultado.setNumerador(n1.getNumerador()*n2.getNumerador());
        resultado.setDenominador(n1.getDenominador()*n2.getDenominador());
        resultado.expresionReducida();
        return resultado;
    }
    
    static Racional dividirRacional(Racional n1, Racional n2){
        
        Racional resultado = new Racional();
        resultado.setNumerador(n1.getNumerador()*n2.getDenominador());
        resultado.setDenominador(n1.getDenominador()*n2.getNumerador());
        resultado.expresionReducida();
        return resultado;
    }
}
