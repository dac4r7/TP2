/*



 */
package Ejer2;

/**
 *
 * @author Diego A. Cesarin
 */
public class CajadeAhorro extends CuentaBancaria {

    private int interes ;
    private double saldo;
    
    CajadeAhorro(double saldo, int interes){
        this.saldo = saldo;
        this.interes = interes;
    }
    
    @Override
    public double saldoActual() {
       return saldo;
    }

    @Override
    public void abonarInteres(int monto) {
        double aux;
        System.out.println("El interes a abonar es : " + interes+ "\n");
        
       if(monto > 0){
           aux = interes - monto; 
            interes -= monto ;
            if(aux <= 0){          //    si el monto excede el interes
                System.out.println("Interes abonado");
                saldo += Math.abs(aux);
            }
                
        }
    }

    @Override
    public void retirar(int monto) {
       if(monto <= 0 ){
            System.out.println("El monto a a retirar no puede ser negativo o cero");
        }if( monto > saldo){
            System.out.println(" El monto a retirar excede el saldo de la cuenta.");
        }else {
            saldo -= monto ;
            System.out.print("El nuevo saldo es :" + saldo+ "\n");
        }
    }

    @Override
    public void ingresar(int monto) {
       if(monto <= 0){
            System.out.println("El monto a ingresar no puede ser negativo o cero");
        }else if(monto >0){
            saldo += monto;
            System.out.print("El nuevo saldo es :" + saldo+ "\n");
        }
    }
    
    
    
}
