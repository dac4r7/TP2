/*


*/
package Ejer11;

/**
 *
 * @author diego
 */
public class MostrarReglasDeJuego extends Estado{
    
    private Jugador jugador;
    
    public MostrarReglasDeJuego(Jugador jugador){
        super(jugador);
        this.jugador = jugador;
    }

    @Override
    public int mostrarMenu() {
 
        System.out.println("------------------------------------------REGLAS DE JUEGO------------------------------------------------------");
        System.out.println("| Un jugador tira dos dados. Cada uno tiene seis caras, las cuales contienen uno, dos, tres, cuatro,          |\n" +    
                           "| cinco y seis puntos negros, respectivamente. Una vez que los dados dejan de moverse, se calcula la  suma    |\n" +
                           "| de los puntos negros en las dos caras superiores. Si la suma es 7 u 11 en el primer tiro, el jugador gana.  |\n" +
                           "| Si la suma es 2, 3 o 12 en el primer tiro (llamado Craps), el jugador pierde (es decir,la CASA gana).       | \n" +
                           "| Si la suma es 4, 5, 6, 8, 9 o 10 en el primer tiro, esta suma se convierte en el PUNTO del jugador.         | \n" +
                           "| Para ganar, el jugador debe seguir tirando los dados hasta que salga otra vez -su punto- (es decir,         |\n" +
                           "| que tire ese mismo valor de punto). El jugador pierde si tira un 7 antes de llegar a su punto.              |"+"\n");
                         
       return 0; 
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
     }

    @Override
    public void setEstadoJugador(Jugador jugador) {
     }
    
    
}
