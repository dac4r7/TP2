/*

 */
package Ejer10;

/**
 *
 * @author Diego A. Cesarin
 */
public class Racional {
    
   private int numerador=0;
   private int denominador=1;

    public Racional(int numerador, int denominador) {
        this.numerador = numerador;
        this.denominador = denominador;
        expresionReducida() ;   
    }

    public Racional() {
    }
    
 
    public void expresionReducida(){
         int multiplo=1;
         int aux1,aux2;
        
        //transformo el numero a su minima expresion
        try{
       
            if(numerador%denominador==0){
                numerador = numerador/denominador;
                denominador = 1;    
            
            }else if(denominador % numerador ==0 ){
                 denominador = denominador/numerador;
                 numerador = 1;
             
             }else if(numerador != denominador){
                    for(int i = 2 ; i < 11 ; i++){
                        if(numerador%i ==0)
                        {
                          if(denominador%i == 0){
                             numerador= numerador/i;
                             denominador = denominador/i;
                          }                        
                        }                      
                    }                    
                  }            
        }catch(Exception ae){
            System.out.println("El denominador no puede ser cero");
            denominador = 1;
        }  
       
   }
    
    public String devolverRacional(){
        
        return String.valueOf(numerador) + "/" + String.valueOf(denominador);
    }
    
    public String devolverFlotante(){
        float flotante =(float)numerador / denominador;
          return String.valueOf(Math.round(flotante*100.00)/100.00);
    }

    public int getNumerador() {
        return numerador;
    }

    public int getDenominador() {
        return denominador;
    }

    public void setNumerador(int numerador) {
        this.numerador = numerador;
    }

    public void setDenominador(int denominador) {
        this.denominador = denominador;
    }
   
}
