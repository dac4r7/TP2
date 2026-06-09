/*


 */
package Ejer3;

/**
 *
 * @author Diego A. Cesarin
 */
public class Factura {
    
    private int numerofactura=0;
    private int numeroarticulo;
    private String descripcion;
    private int cantidadarticulos;
    private double precio;
    
    public Factura( int numeroarticulo, String descripcion , int cantidadarticulos, double precio){
      
        this.numeroarticulo = numeroarticulo;
        this.descripcion = descripcion;
        this.cantidadarticulos = cantidadarticulos;
        this.precio = precio;
    }

    public int getNumerofactura() {
        return numerofactura;
       
    }

    public void setNumerofactura(int numerofactura) {
        this.numerofactura = numerofactura;
    }

    public int getNumeroarticulo() {
        return numeroarticulo;
    }

    public void setNumeroarticulo(int numeroarticulo) {
        this.numeroarticulo = numeroarticulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidadarticulos() {
        return cantidadarticulos;
    }

    public void setCantidadarticulos(int cantidadarticulos) {
        this.cantidadarticulos = cantidadarticulos;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    public double obtenerMontoFactura(){
      
        if( this.precio < 0){
            this.precio = 0.0;
        }
        if( this.cantidadarticulos < 0 ) {
        this.cantidadarticulos = 0;
        } 
        
        return this.precio * this.cantidadarticulos;
    }
    
    @Override
    public String toString(){
           
        return "####################################################\n"+
                "Numero de factura " +  this.numerofactura + 
               "\n\n Descripcion  " +  "       Cantidad  " +"   Precio    \n\n" +
               this.descripcion + "     "+ "         " + this.cantidadarticulos +
                "       " + this.precio + "\n" +"\n     \n"+
                "total                                  "+obtenerMontoFactura()+
                "\n####################################################\n";           
    }
    
}
