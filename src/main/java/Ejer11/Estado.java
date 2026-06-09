/*
Clase estado(abstracta): patron state
 */
package Ejer11;

import Ejer11.Jugador;

/**
 *
 * @author Diego A. Cesarin
 */
public abstract class Estado {
    
   private Jugador jugador;
   
   Estado(Jugador jugador){
       this.jugador = jugador;
   }
   
    public abstract int mostrarMenu();
    
    public abstract void iniciarJuego();      
      
    public abstract void iniciarJuegoConApuesta( );
   
    public abstract void mostrarReglasDeJuego();
    
    public abstract void salir();
     
    public abstract void setEstadoJugador(Jugador jugador);
    
}
