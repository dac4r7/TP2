/*
 
Clase: complejo

 */
package Ejer9;

/**
 *
 * @author Diego Adrian Cesarin
 */
public class Complejo {
    
    private float real=0.0f;
    private float imaginaria=0.0f;

    public Complejo(float real, float imaginaria) {
        this.real = real;
        this.imaginaria = imaginaria;
    }

    public Complejo() {
    }
      
    public float getReal() {
        return real;
    }

    public float getImaginaria() {
        return imaginaria;
    }

    public void setReal(float real) {
        this.real = real;
    }

    public void setImaginaria(float imaginaria) {
        this.imaginaria = imaginaria;
    }
    
    public String imprimirNumero(){
        return "("+String.valueOf(real) + " + " + String.valueOf(imaginaria)+"i"+")";
       
    }
    
    
}
