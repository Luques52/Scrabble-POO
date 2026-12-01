package scrabble.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AtrilTest {

    // si el jugador pide una letra que no tiene, el atril lanza la excepción
    @Test
    public void sacarLetraQueNoEstaLanzaExcepcion() throws Exception
    {
        Atril atril = new Atril();
        atril.agregarFicha(new Ficha("A", 1));
        assertThrows(FichaNoEncontradaException.class, () -> atril.sacarFicha("Z"));
    }

    // si meto 7 fichas el atril queda lleno
    @Test
    public void sieteFichasLlenanElAtril() throws Exception
    {
        Atril atril = new Atril();
        for (int i = 0; i < 7; i++)
        {
            Ficha ficha = new Ficha("A", 1);
            atril.agregarFicha(ficha);
        }
        assertTrue(atril.estaLleno());
    }
}