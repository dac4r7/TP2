/*



 */
package Ejer5;

/**
 *
 * @author diego
 */
public class Fecha {
    
    private int dia ;
    private int mes ;
    private int anio;
    private String messtring ;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
         
    }
   
    public Fecha(String mes , int dia , int anio){
        this.messtring = mes;
        this.dia = dia;
        this.anio = anio;
    }
    
    public Fecha(int dia , String mes , int anio){
        this.messtring = mes;
        this.dia = dia;
        this.anio = anio;
    }
    
    public void mostrarFecha(int dia , int mes , int anio){
        System.out.println("Fecha : " + dia + "/" + mes + "/" + anio);
    }
    public void mostrarFecha(String mes , int dia , int anio){
        System.out.println("Fecha : " + mes + " " + dia +", " + anio);
    }
    public void mostrarFecha(int dia , String mes , int anio){
        System.out.println("Fecha : " + dia + " " + mes + " " + anio%100); 
    }
    
}
