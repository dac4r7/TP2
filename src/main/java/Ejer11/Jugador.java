/*
Clase : jugador
 */
package Ejer11;

import java.util.Scanner;

/**
 *
 * @author Diego Adrian Cesarin
 */
public class Jugador {
    
    private int saldo = 1000;  //saldo inicial
    private String nombre ;
    private Estado estadodejuego;//este objeto puede ser de cualquiera de los tipos de estado(clase abstracta) 
    private Scanner dato = new Scanner(System.in);
    
    
    public Jugador() {
        
        System.out.println("Ingrese un nombre para el Jugador: ");
        this.nombre =  dato.nextLine() ;
        System.out.println("BIENVENID@ : " + getNombre());
             
        this.estadodejuego = new Menu(this);//seleccionamos al estado actual como el del menu
       
    }

    public String getNombre() {
        return nombre;
    } 

    public int getSaldo() {
        return saldo;
    }
    
    public void setEstado(Estado estadodejuego){
        this.estadodejuego = estadodejuego;
        estadodejuego.setEstadoJugador(this);
    }

    public Estado getEstadodejuego() {
        return estadodejuego;
    }

    public void iniciarJuego(){
       this.estadodejuego.iniciarJuego();
    }      
      
    public void iniciarJuegoConApuesta( ){
        this.estadodejuego.iniciarJuegoConApuesta();
    }
   
    public void mostrarReglasDeJuego(){
        this.estadodejuego.mostrarReglasDeJuego();
    }
    
    public void salir(){
        this.estadodejuego.salir();
    }
     
    
}
