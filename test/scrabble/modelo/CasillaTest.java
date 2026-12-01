package scrabble.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CasillaTest {

    // una casilla recién creada no tiene ficha así que no aporta los puntos
    @Test
    public void casillaVaciaValeCero() {
        Casilla casilla = new Casilla(TipoCasilla.DOBLE_LETRA);
        assertEquals(0, casilla.calcularValor());
    }

    // Una ficha C que vale 3 esta en una casilla triple letra tiene que valer 9
    @Test
    public void tripleLetraTriplicaElValor() throws Exception
    {
        Casilla casilla = new Casilla(TipoCasilla.TRIPLE_LETRA);
        Ficha ficha = new Ficha("C", 3);
        casilla.colocarFicha(ficha);
        assertEquals(9, casilla.calcularValor());
    }

    // Aunque este en doble palabra no tendria que multiplicar el valor de la letra
    @Test
    public void doblePalabraNoMultiplicaLaLetra() throws Exception
    {
        Casilla casilla = new Casilla(TipoCasilla.DOBLE_PALABRA);
        Ficha ficha = new Ficha("C", 3);
        casilla.colocarFicha(ficha);
        assertEquals(3, casilla.calcularValor());
    }
}