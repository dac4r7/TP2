/*

Clase iniciar con apuesta , implementa Estado
esta clase es similar a IniciarJuego solo que incorpora las apuestas

 */
package Ejer11;

import java.util.Scanner;

/**
 *
 * @author Diego A. Cesarin
 */
public class IniciarJuegoConApuesta extends Estado {
      private Jugador jugador;
    private int saldoBanca;
    private int apuestadejugador = 100;
    private boolean primertiro = true;
    private boolean jugadorgana = false;
    private boolean jugadorpierde = false;    
    private int tirodedado=0;
    private boolean aunpuntoparaganar = false;
   
    public IniciarJuegoConApuesta(Jugador jugador){
        super(jugador);
        this.jugador = jugador;
        this.saldoBanca = 1000;
       
    }
    
    @Override
    public int mostrarMenu() {  //Este es el menu del estado iniciarJuego
          Scanner cantidad = new Scanner(System.in);
          int opcion=0; 
       do{
          System.out.println("1.Hacer una apuesta (por defecto $100.0) Su saldo es-> $" + saldoBanca);        
          System.out.println("2.Lanzar Dados");
          System.out.println("3.Volver al menu"); 
          mostrarMensaje();
          try{
             opcion = cantidad.nextInt();          
          }catch( Exception e){
              System.out.println("La opcion ingresada debe ser un numero");            
          }finally{
              if(opcion > 3 && opcion <1 )
              {   System.out.println("Elija una opcion valida 1 , 2 o 3");}
              if( opcion ==1 ){
                  hacerApuesta();
              }else if(opcion == 2){
                  iniciarJuego();
                  System.out.println("apuesta del jugador: " + apuestadejugador);
              }
          }
         }while( opcion != 3 );   
           return opcion;  
    }
    
    @Override
    public void iniciarJuego() { //inicia el juego lanzando el menu de este estado
         Scanner tecla = new Scanner(System.in);
        int opcion, dadoI, dadoII;
         boolean opcionvalida = false;
         System.out.println(">>>>>>>> INICIANDO JUEGO >>>>>>>>>>");
         
         //opcion = jugador.getEstadodejuego().mostrarMenu();
         // if( opcion == 1)
        //  { 
              do{
              System.out.println("Lanzando Dados...");
              dadoI = numeroAleatorio();
              dadoII = numeroAleatorio();
              System.out.println(" Dado I : "+ mostrarDado(dadoI) );
              System.out.println(" Dado II: "+ mostrarDado(dadoII));
              evaluarResultados(dadoI , dadoII);
              System.out.println("Presione ENTER para Lanzar dados..");
              tecla.nextLine();
              }while(!jugadorgana && !jugadorpierde);  //si no pierde o no gana seguimos tirando dados
        //  }
          if(jugadorgana){
            saldoBanca = saldoBanca + apuestadejugador ;
            mostrarResultado();//jugador gano
            reiniciarVariables();
          }else if(jugadorpierde){
            saldoBanca = saldoBanca - apuestadejugador ;  
            mostrarResultado();//jugador perdio
            reiniciarVariables();
          }    
    }

    private void hacerApuesta(){
        Scanner cantidad = new Scanner(System.in); 
        int dato = apuestadejugador;
        boolean apuestarealizada = false;
        System.out.print(">>----------INGRESE LA APUESTA A REALIZAR------------------->> ");
        System.out.println(" Saldo : "+ saldoBanca);
         mostrarMensaje();
        do{          
          try{
             dato = cantidad.nextInt();          
          }catch( Exception e){
              System.out.println("La opcion ingresada debe ser un numero");            
           }finally{
                    if( dato > saldoBanca  )  //apuesta mayor al saldo
                    {   System.out.println("No se pudo hacer la apuesta ,no puedes superar tu saldo ");
                    }else if( dato < 50 ){  //apuesta mejor a 50
                            System.out.println("La apuesta minima es de $50");
                           }
                        if( dato <= saldoBanca && dato > 49  )//apuesta valida
                          {   apuestadejugador = dato ;                           
                              System.out.println("Su Apuesta es de : "+ apuestadejugador);
                             apuestarealizada = true;
                          }
                         }                        
         }while( !apuestarealizada );          
    }
    
      private void reiniciarVariables(){
        jugadorgana = false;
        jugadorpierde = false;
        tirodedado= 0;
        aunpuntoparaganar = false;
        primertiro = true;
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
     
     public void evaluarResultados(int dadoI, int dadoII){
/*         Un jugador tira dos dados. Cada uno tiene seis caras, las cuales contienen uno, dos, tres, cuatro,
cinco y seis puntos negros, respectivamente. Una vez que los dados dejan de moverse,
se calcula la suma de los puntos negros en las dos caras superiores. Si la suma es 7 u 11 en el primer tiro,
el jugador gana. Si la suma es 2, 3 o 12 en el primer tiro (llamado “Craps”), el jugador pierde (es decir,
la “casa” gana). Si la suma es 4, 5, 6, 8, 9 o 10 en el primer tiro, esta suma se convierte en el “punto” del jugador.
Para ganar, el jugador debe seguir tirando los dados hasta que salga otra vez “su punto” (es decir,
que tire ese mismo valor de punto). El jugador pierde si tira un 7 antes de llegar a su punto.*/
        if(aunpuntoparaganar){
            System.out.println("RECUEDE TIENE QUE SACAR UN " + tirodedado+ " PARA GANAR SI SACA UN 7 PIERDE..");
        }
        if(primertiro){
            if(dadoI + dadoII ==7 || dadoI + dadoII ==11){
               setJugadorGana(true);             
            }else if(dadoI + dadoII == 2 || dadoI + dadoII == 3 || dadoI + dadoII == 12){
                setJugadorPierde(true);
            }else if((dadoI + dadoII == 4 || dadoI + dadoII == 5 || dadoI + dadoII == 6
                     || dadoI + dadoII == 8 || dadoI + dadoII == 9 || dadoI + dadoII == 10)&& tirodedado== 0){
                setPuntoDeDado(dadoI + dadoII);               
            }primertiro= false; //marcamos que ya tiro una vez
        }else if(!primertiro){
            if(tirodedado != 0 && tirodedado == dadoI + dadoII && aunpuntoparaganar){//tirodedado !=0 implica que ya tiene un punto el jugador
                setJugadorGana(true);
                System.out.println("Usted HA GANADO .Su nuevo saldo es de : " + (saldoBanca + apuestadejugador));
            }else if( tirodedado != 0 && dadoI + dadoII == 7){
                setJugadorPierde(true);             
                   System.out.println("Usted HA PERDIDO .Su nuevo saldo es de : " + (saldoBanca - apuestadejugador) );
            }
        }    
         mostrarMensaje();
     }
     
     private String mostrarDado(int dado){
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
        if(this.primertiro)
            primertiro=false;
    }
    private void setJugadorGana(Boolean estado){
        this.jugadorgana = estado;
    }
    
    private void setJugadorPierde(Boolean estado){
        this.jugadorpierde = estado;
    }
    
    private void setPuntoDeDado(int punto){
        this.tirodedado = punto;
        System.out.println("Usted ha alcanzado el punto de dado "+ tirodedado + " TIENE QUE VOLVER A SACAR ESTA SUMA PARA GANAR");
        aunpuntoparaganar = true;
    }
    
    private void mostrarResultado(){
        if(jugadorgana){
          System.out.println("############-FELICIDADES-HAS-GANADO!!-################");
          System.out.println("###########*########   ##  ################*##########");
          System.out.println("#######*####*#####   #****#   ########*###############");
          System.out.println("############*### #    #**#   # ####*##################");
          System.out.println("#######*####### ##     ##    ## ##########*###########");
          System.out.println("################## #        # ########*###############");
          System.out.println("#####*#####*########## ## #########*#######*##########");
          System.out.println("#######################  #############################");
          System.out.println("########*###########  ****  ##########*###############");
          System.out.println("######################################################");        
        }else if(jugadorpierde){
          System.out.println("#####################################################"); 
          System.out.println("# ##### ###  ##   ###### HAZ PERDIDO ################"); 
          System.out.println("# #### # # #### #####################################"); 
          System.out.println("# #### # ### ##  ###### LA BANCA GANA!! #############"); 
          System.out.println("# #### # #### # #####################################"); 
          System.out.println("#   ### ### ###   ### SUERTE PARA LA PROXIMA !#######"); 
          System.out.println("#####################################################");           
        }
    }
}
