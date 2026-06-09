/*

 */
package Ejer7;

import java.util.ArrayList;

/**
 *
 * @author Diego Adrian Cesarin
 */
public class Vendedor {
   
    private int numerodevendedor;
    private int cantidaddeproductos = 5;
    private int totalventas = 0;
    private Producto[] productosvendidos = new Producto[cantidaddeproductos];

    public Producto[] getProductosvendidos() {
        return productosvendidos;
    }

    public Vendedor(int numerodevendedor) {
        this.numerodevendedor = numerodevendedor;
        for(int i = 0 ;i<cantidaddeproductos;i++){
            //creamos productos y le asignamos un precio
            productosvendidos[i] = new Producto(i,20+i*10) ;
        }
        
    }
    
    public void agregarProducto(int numerodeproducto, int cantidad){
           for(Producto p : getProductosvendidos()){
            if(p.getNumerodeproducto() == numerodeproducto)
            {   p.agregarVenta(cantidad);}
        }      
    }

    public void setTotalventas(int totalventas) {
        this.totalventas = totalventas;
    }

    public int getNumerodevendedor() {
        return numerodevendedor;
    }

    public int getCantidaddeproductos() {
        return cantidaddeproductos;
    }
    
    
}
