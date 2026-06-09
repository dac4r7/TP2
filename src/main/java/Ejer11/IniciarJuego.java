/*

Clase IniciarJuego hereda de Estado

 */
package Ejer11;

import java.util.Scanner;

/**
 *
 * @author Diego A Cesarin
 */
public class IniciarJuego extends Estado {
    private Jugador jugador;
    private boolean primertiro = true;//va a hacer su primer tiro cuando lo realizo queda en false
    private boolean jugadorgana = false; //bandera que indica si gano el jugador
    private boolean jugadorpierde = false; //bandera que indica si perdio el jugador
    private int tirodedado=0;       //entero que toma valores de la suma del tiro de dado que le dio un punto
    private boolean aunpuntoparaganar = false;  //bandera que indica que ya tiene un punto y esta a un punto mas de ganar
   
    public IniciarJuego(Jugador jugador){
        super(jugador);
        this.jugador = jugador;
    }
    
    @Override
    public int mostrarMenu() {  //Este es el menu del estado iniciarJuego
     
      Scanner cantidad = new Scanner(System.in);
          int opcion=0; 
        System.out.println("MODO NORMAL : LAS REGLAS NORMALES SIN APUESTAS");
        
       do{
          System.out.println("1.Lanzar Dados");
          System.out.println("2.Volver al menu"); 
          try{
             opcion = cantidad.nextInt();          
          }catch( Exception e){
              System.out.println("La opcion ingresada debe ser un numero");            
          }finally{
              if(opcion > 2 && opcion <1)
              { System.out.println("La opcion debe ser valida ! (1 o 2)");}
              if(opcion ==1)
                  iniciarJuego();
              }
         }while(opcion != 2  );  
        System.out.println("llegue aca");
           return opcion;  
    }
    
    @Override
    public void iniciarJuego() { //inicia el juego lanzando el menu de este estado
         Scanner tecla = new Scanner(System.in);
        int opcion, dadoI, dadoII;
         boolean opcionvalida = false;
          
          do{
                  mostrarMensaje();
              System.out.println("Lanzando Dados...");
              dadoI = numeroAleatorio();
              dadoII = numeroAleatorio();
           
              System.out.println(" Dado I : "+ mostrarDado(dadoI) );
              System.out.println(" Dado II: "+ mostrarDado(dadoII));
                          
              evaluarResultados(dadoI , dadoII);
               System.out.println("Presione ENTER para continuar");
                tecla.nextLine();
             
              }while(!jugadorgana && !jugadorpierde);  //si no pierde o no gana seguimos tirando dados
     
          if(jugadorgana){          //gana imprime un cartel y reinicia variables al igual que si pierde
            mostrarResultado();//jugador gano
            reiniciarVariables();
          }else if(jugadorpierde){
            mostrarResultado();//jugador perdio
            reiniciarVariables();
          }           
    }

    private void reiniciarVariables(){
        jugadorgana = false;
        jugadorpierde = false;
        tirodedado= 0;
        aunpuntoparaganar = false;
        primertiro = true;
    }
            
    @Override
    public void iniciarJuegoConApuesta() {
     }

    @Override
    public void mostrarReglasDeJuego() {
    }

    @Override
    public void salir() {
    }

    @Override
    public void setEstadoJugador(Jugador jugador) {
    }
    
     public int numeroAleatorio(){    
        return (int)(Math.random()*6+1);
    }
    
    private void mostrarMensaje(){
        
      int seleccion = (int)((Math.random()*7)+1) ;
      
      switch(seleccion){
          case 1:
              System.out.println("\"Lo siento.\n" + "Se quedo sin fondos! ");
              break;
          case 2:
              System.out.println("Oh, se esta yendo a la quiebra, verdad?”,o “Oh, vamos, arriesguese!");
              break;
          case 3:
              System.out.println("La hizo en grande");
              break;
          case 4:
              System.out.println("Ahora es tiempo de cambiar sus fichas por efectivo!");
              break;
          case 5:
              System.out.println("Arriesguese un poco mas");
              break;    
          case 6:
              System.out.println("Haga sus Apuestas!");
              break;    
          case 7:
              System.out.println("Esta es su oportunidad!");
              break;     
      }
    }
     
     public void evaluarResultados(int dadoI, int dadoII){
/*         Un jugador tira dos dados. Cada uno tiene seis caras, las cuales contienen uno, dos, tres, cuatro,
cinco y seis puntos negros, respectivamente. Una vez que los dados dejan de moverse,
se calcula la suma de los puntos negros en las dos caras superiores. Si la suma es 7 u 11 en el primer tiro,
el jugador gana. Si la suma es 2, 3 o 12 en el primer tiro (llamado “Craps”), el jugador pierde (es decir,
la “casa” gana). Si la suma es 4, 5, 6, 8, 9 o 10 en el primer tiro, esta suma se convierte en el “punto” del jugador.
Para ganar, el jugador debe seguir tirando los dados hasta que salga otra vez “su punto” (es decir,
que tire ese mismo valor de punto). El jugador pierde si tira un 7 antes de llegar a su punto.*/
/*System.out.println("suma dados : "+(dadoI + dadoII) );
System.out.println("primertiro : "+primertiro );
System.out.println("jugador gana : "+jugadorgana );
System.out.println("jugador pierde : "+jugadorpierde );
System.out.println("tirodedado: "+tirodedado );*/
        if(primertiro){  //casos para el primer tiro
            if(dadoI + dadoII ==7 || dadoI + dadoII ==11){
               setJugadorGana(true); 
             
            }else if(dadoI + dadoII == 2 || dadoI + dadoII == 3 || dadoI + dadoII == 12){
                setJugadorPierde(true);
               
            }else if((dadoI + dadoII == 4 || dadoI + dadoII == 5 || dadoI + dadoII == 6
                     || dadoI + dadoII == 8 || dadoI + dadoII == 9 || dadoI + dadoII == 10)&& tirodedado== 0){
                setPuntoDeDado(dadoI + dadoII);
               }
           primertiro = false; //marcamos que ya tiro una vez
           
        }else if(!primertiro){   //casos para cuando ya tiro al menos una vez
            if(tirodedado != 0 && tirodedado == dadoI + dadoII && aunpuntoparaganar){//tirodedado !=0 implica que ya tiene un punto el jugador
                setJugadorGana(true);
            }else if( tirodedado != 0 && dadoI + dadoII == 7){
                setJugadorPierde(true);
            }
        }     
     }
     
     private String mostrarDado(int dado){//grafico de los dados
        StringBuilder sb = new StringBuilder();
         switch(dado){
             case 1:
                 sb.append("\n"+ " _____"); 
                 sb.append("\n"+ "|     |"); 
                 sb.append("\n"+ "|  °  |"); 
                 sb.append("\n"+ "|_____|");
                 break;
             case 2:
                 sb.append("\n"+ " _____"); 
                 sb.append("\n"+ "|  °   |"); 
                 sb.append("\n"+ "|     |"); 
                 sb.append("\n"+ "|__°__|"); 
                 break;                 
             case 3:
                 sb.append("\n"+ " _____"); 
                 sb.append("\n"+ "|    °|"); 
                 sb.append("\n"+ "|  °  |"); 
                 sb.append("\n"+ "|°____|");  
                  break;
             case 4:
                 sb.append("\n"+ " _____"); 
                 sb.append("\n"+ "|°   °|"); 
                 sb.append("\n"+ "|     |"); 
                 sb.append("\n"+ "|°___°|");
                  break;
             case 5:
                 sb.append("\n"+ " _____"); 
                 sb.append("\n"+ "|°   °|"); 
                 sb.append("\n"+ "|  °  |"); 
                 sb.append("\n"+ "|°___°|");
                  break;
             case 6:
                 sb.append("\n"+ " _____"); 
                 sb.append("\n"+ "|°   °|"); 
                 sb.append("\n"+ "|°   °|"); 
                 sb.append("\n"+ "|°___°|");                     
         }
      return sb.toString();
     }
     
    private void setPrimerTiro(){
          primertiro=false;
    }
    private void setJugadorGana(Boolean estado){
        this.jugadorgana = estado;
    }
    
    private void setJugadorPierde(Boolean estado){
        this.jugadorpierde = estado;
    }
    
    private void setPuntoDeDado(int punto){//activa la bandera de punto de dado
        this.tirodedado = punto;
        System.out.println("Usted ha alcanzado el punto de dado "+ tirodedado + " TIENE QUE VOLVER A SACAR ESTA SUMA PARA GANAR");
        System.out.println("Si la suma saca un 7 en alguna tirada pierde el juego! ");
               aunpuntoparaganar = true;
    }
    
    private void mostrarResultado(){
        if(jugadorgana){
          System.out.println("##########-FELICIDADES-HAS-GANADO!!-###############");
          System.out.println("#########*########   ##  ################*#########");
          System.out.println("#####*####*#####   #****#   ########*##############");
          System.out.println("##########*### #    #**#   # ####*################");
          System.out.println("#####*####### ##     ##    ## ##########*##########");
          System.out.println("################ #        # ########*##############");
          System.out.println("###*#####*########## ## #########*#######*#########");
          System.out.println("#####################  ############################");
          System.out.println("######*###########  ****  ##########*###############");
          System.out.println("####################################################");        
        }else if(jugadorpierde){
          System.out.println("####################################################"); 
          System.out.println("# ##### ###  ##   ###### HAZ PERDIDO ################"); 
          System.out.println("# ####   # #### #####################################"); 
          System.out.println("# ####   ### ##  ###### LA BANCA GANA!! #############"); 
          System.out.println("# ####   #### # ####################################"); 
          System.out.println("#   ### ### ###   ### SUERTE PARA LA PROXIMA !######"); 
          System.out.println("####################################################");           
        }
    }
}
