/*

 */
package Ejer6;

/**
 *
 * @author diego
 */
public class Vendedor {
    
    private int sueldobase = 2000;
    private double comision = 0.06;
    private String nombre;
    private  ListaArticulos articulos;
    
    public Vendedor(String nombre, ListaArticulos articulos){
        this.nombre = nombre;
        this.articulos = articulos;
    }
    
    public void mostrarsueldo(){
        double total=0;
             
        System.out.println("\nSueldo por ventas de "+ nombre);
        for(int i= 0 ; i < articulos.getCantidadarticulos() ; i++ ){
          System.out.println("Articulo "+ i +" Precio: "+articulos.getPrecioarticulo(i) +" Nro de Art : "+
                  +articulos.getVentas()[i] +"  Subtotal-> "+
                  Math.round ( articulos.getVentas()[i]* articulos.getPrecioarticulo(i)*100.0)/100.0 );//redondeo a 2dec
        total += articulos.getVentas()[i]* articulos.getPrecioarticulo(i);
        }
        System.out.println("                                        Total Vendido: "+ Math.round(total*100.0)/100.0 );
        System.out.println(" Sueldo base = "+ sueldobase+ "  Comision(6%) : "+Math.round(total*100.0*comision )/100.0);
        System.out.println(" Sueldo Bruto total : " + Math.round((sueldobase+total*comision)*100.0)/100.0 +"\n");
    }
}
