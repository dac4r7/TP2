/*

 */
package Ejer4;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author Diego A Cesarin
 */
public class Rectangulo {
    
    private float longitud = 1.0f;
    private float anchura = 1.0f;

    public Rectangulo(float longitud , float anchura) {
        this.setAnchura(anchura);
        this.setLongitud(longitud);
    }

    public Rectangulo() {
    }

    
    public float getLongitud() {
        return longitud;
    }

    public void setLongitud(float longitud) {
       
        if(longitud > 0.0f && longitud <20.0f){
        this.longitud = longitud;
        }else{
            System.out.println("La Longitud deber ser mayor a 0.0 y menor a 20.0");
        }
    }

    public float getAnchura() {
        return anchura;
    }

    public void setAnchura(float anchura) {
        if(anchura > 0.0f && anchura < 20.0f){
              this.anchura = anchura;
        }else {
            System.out.println("La Anchura debe tener valores entre 0.0 y 20.0");
        }    
    }
      
    public float area(){
        return this.getLongitud() *this.getAnchura();
    }
    public float perimetro(){
       return 2*this.getAnchura() + 2*this.getLongitud();       
    }
}
