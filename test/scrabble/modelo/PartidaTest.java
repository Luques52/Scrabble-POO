package scrabble.modelo;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class PartidaTest {

    // primera jugada CASA horizontal pasando por el centro vale (3+1+1+1) x 2 = 12
    @Test
    public void jugarCasaPorElCentroSumaDoce() throws Exception
    {
        Diccionario diccionario = new Diccionario();
        diccionario.agregarPalabra("CASA");
        Partida partida = new Partida(diccionario);
        partida.agregarJugador("Ana");
        partida.agregarJugador("Beto");

        // le doy a Ana las fichas a mano sin iniciar para que no sean al azar
        Jugador ana = partida.getJugadorActual();
        ana.getAtril().agregarFicha(new Ficha("C", 3));
        ana.getAtril().agregarFicha(new Ficha("A", 1));
        ana.getAtril().agregarFicha(new Ficha("S", 1));
        ana.getAtril().agregarFicha(new Ficha("A", 1));

        partida.jugarPalabra(List.of("C", "A", "S", "A"), 7, 5, true);

        assertEquals(12, ana.getPuntaje());
    }

    // la primera jugada tiene que pasar por el centro si no no vale y no suma puntos
    @Test
    public void palabraFueraDelCentroFalla() throws Exception
    {
        Diccionario diccionario = new Diccionario();
        diccionario.agregarPalabra("CASA");
        Partida partida = new Partida(diccionario);
        partida.agregarJugador("Ana");
        partida.agregarJugador("Beto");

        // le doy a Ana las fichas a mano sin iniciar para que no sean al azar
        Jugador ana = partida.getJugadorActual();
        ana.getAtril().agregarFicha(new Ficha("C", 3));
        ana.getAtril().agregarFicha(new Ficha("A", 1));
        ana.getAtril().agregarFicha(new Ficha("S", 1));
        ana.getAtril().agregarFicha(new Ficha("A", 1));

        assertThrows(PalabraInvalidaException.class, () -> partida.jugarPalabra(List.of("C", "A", "S", "A"), 3, 8, true));

        assertEquals(0, ana.getPuntaje());
    }
}