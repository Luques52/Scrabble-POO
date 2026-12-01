package scrabble.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TableroTest {

    // la esquina de arriba a la izquierda es triple palabra
    @Test
    public void esquinaEsTriplePalabra()
    {
        Tablero tablero = new Tablero();
        assertEquals(TipoCasilla.TRIPLE_PALABRA, tablero.getCasilla(0, 0).getTipo());
    }

    // el centro del tablero es doble palabra osea seria la estrella de inicio
    @Test
    public void centroEsDoblePalabra()
    {
        Tablero tablero = new Tablero();
        assertEquals(TipoCasilla.DOBLE_PALABRA, tablero.getCasilla(7,7).getTipo());
    }

    // CASA horizontal en la fila 7 pasando por el centro el cual seria doble palabra: (3+1+1+1) x 2 = 12
    @Test
    public void casaPorElCentroValeDoce() throws Exception
    {
        Tablero tablero = new Tablero();
        tablero.colocarFicha(new Ficha("C", 3), 7, 5);
        tablero.colocarFicha(new Ficha("A", 1), 7, 6);
        tablero.colocarFicha(new Ficha("S", 1), 7, 7);
        tablero.colocarFicha(new Ficha("A", 1), 7, 8);
        assertEquals(12, tablero.calcularPuntaje(7, 5, true, 4));
    }

    // si pongo C,A,S,A en fila, leerpalabra devuelve "CASA"
    @Test
    public void leerCasaDevuelveElTexto() throws Exception
    {
        Tablero tablero = new Tablero();
        tablero.colocarFicha(new Ficha("C", 3), 7, 5);
        tablero.colocarFicha(new Ficha("A", 1), 7, 6);
        tablero.colocarFicha(new Ficha("S", 1), 7, 7);
        tablero.colocarFicha(new Ficha("A", 1), 7, 8);
        assertEquals("CASA", tablero.leerPalabra(7,5, true, 4));
    }
}