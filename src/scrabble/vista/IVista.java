package scrabble.vista;

import scrabble.controlador.Controlador;
import scrabble.modelo.Jugador;
import scrabble.modelo.Tablero;

import java.util.List;

// lo que tiene que saber hacer cualquier vista del Scrabble (consola o gráfica)
public interface IVista {
    // le dice a la vista quién es su controlador
    void setControlador(Controlador controlador);

    // arranca la vista: pide los jugadores y empieza a pedir jugadas
    void iniciar();

    // dibuja el tablero con las fichas puestas
    void mostrarTablero(Tablero tablero);

    // muestra de quién es el turno, su atril y los puntajes de todos
    void mostrarTurno(Jugador jugadorActual, List<Jugador> jugadores);

    // muestra un mensaje de error (por ejemplo, "la palabra no existe")
    void mostrarError(String mensaje);

    // muestra que terminó la partida y los puntajes finales
    void mostrarFinDePartida(List<Jugador> jugadores);
}
