package scrabble.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JugadorTest {

    // un jugador nuevo arranca con 0 puntos
    @Test
    public void jugadorNuevoArrancaEnCero()
    {
        Jugador jugador = new Jugador("Mateo");
        assertEquals(0, jugador.getPuntaje());
    }

    // si le sumo 12 y después 5 el puntaje tiene que acumularse a 17
    @Test
    public void sumarPuntosAcumula()
    {
        Jugador jugador = new Jugador("Mateo");
        jugador.sumarPuntos(12);
        jugador.sumarPuntos(5);
        assertEquals(17, jugador.getPuntaje());
    }
}
