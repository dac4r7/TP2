/*

 */
package Ejer8;

/**
 *
 * @author diego
 */
public class CuentaDeAhorros {

    public static double tasaInteresAnual;
    private double saldoAhorros;
    private  double interesmensual ;

    public CuentaDeAhorros(double saldoAhorros) {
        this.saldoAhorros = saldoAhorros;
        this.interesmensual = interesmensual;
    } 
        
    public void calcularlnteresMensual(){
        double saldoanterior = saldoAhorros;
       interesmensual = saldoAhorros*tasaInteresAnual/12;
       saldoAhorros += interesmensual; 
       System.out.println("El saldo inicial es : " +Math.round(saldoanterior*100.00)/100.00 +
                          " El nuevo saldo con interes mensual es : "+Math.round(saldoAhorros*100.00)/100.00);
    }
    
    public static void modificarTasalnteres(double TIA){
       tasaInteresAnual =  TIA;
        System.out.println("La tasa de interes es "+ Math.round(tasaInteresAnual*100.00)/100.00);
    }
    
 }
