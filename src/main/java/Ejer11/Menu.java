/*


clase Menu: hereda de Estado


 */
package Ejer11;

import java.util.Scanner;

/**
 *
 * @author Diego A. Cesarin
 */
public class Menu extends Estado {

    private Jugador jugador;
    
  public Menu(Jugador jugador) {
     super(jugador);
     this.jugador = jugador;
  }

     @Override
    public void iniciarJuego() {
     }

    @Override
    public void iniciarJuegoConApuesta() {
     }

    @Override
    public void mostrarReglasDeJuego() {
    }

    @Override
    public void salir() {
        System.out.println("Saliendo del programa..");
    }

    @Override
    public void setEstadoJugador(Jugador jugador) {
        this.jugador = jugador;
     }

    @Override
    public int mostrarMenu() {   //Menu principal del kuego
        Scanner cantidad = new Scanner(System.in);
          int opcion = 0 ; 
          System.out.println("###################################################");
          System.out.println("##########   ##    ######  ####  ####     #########");  
          System.out.println("#########  ####  #  ####   ####   ##   ##  ########");  
          System.out.println("########  #####  ## #### ## ### #  ##  ############");  
          System.out.println("########  #####   ######    ###   ####   ##########");  
          System.out.println("#########  #### #  ####  ## ###  ##  ###  #########");  
          System.out.println("###########  ## ##  ### #### ##  ####    ##########");  
          System.out.println("###################################################");  
          System.out.println("1.INICIAR JUEGO");
          System.out.println("2.INICIAR CON APUESTA");
          System.out.println("3.REGLAS DE JUEGO");
          System.out.println("4.Salir");
          try{
             opcion = cantidad.nextInt(); 
          }catch( Exception e){
              System.out.println("La opcion ingresada debe ser un numero");            
          }
          switch( opcion ){
            case 1: this.jugador.setEstado( new IniciarJuego(this.jugador) ); //agregamos los vendedores harcodeados a la lista
                    this.jugador.getEstadodejuego().mostrarMenu();                   
                break;
            case 2: 
                this.jugador.setEstado(new IniciarJuegoConApuesta(this.jugador));//rellenamos y mostramos el array bidimencional con las ventas
                this.jugador.getEstadodejuego().mostrarMenu();
                break;
            case 3:
                 this.jugador.setEstado(new MostrarReglasDeJuego(this.jugador) );   
                 this.jugador.getEstadodejuego().mostrarMenu();
                break;
            case 4: salir();
            
            default:
                return opcion; 
           }
          
          this.jugador.setEstado(this);
            return opcion;
     }
       
}
