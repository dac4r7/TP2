/*

 */
package Ejer7;

/**
 *
 * @author Diego Adrian Cesarin
 */
public class Producto {
    
    private int numerodeproducto;
    private int cantidadvendida=0;
    private int precio;

    public Producto(int numerodeproducto,int cantidadvendida ,int precio) {
        this.numerodeproducto = numerodeproducto;
        this.precio = precio;
    }
    public Producto(int numerodeproducto,int precio){
        this.numerodeproducto = numerodeproducto;
        this.precio = precio;
    }

    public int getNumerodeproducto() {
        return numerodeproducto;
    }

    public int getPrecio() {
        return precio;
    }

    public int getCantidadvendida() {
        return cantidadvendida;
    }
    
    public void agregarVenta(int cantidad){
        cantidadvendida += cantidad; 
    }
    
}
