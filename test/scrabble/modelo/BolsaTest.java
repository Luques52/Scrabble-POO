package scrabble.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BolsaTest {

    // una bolsa recién creada no tiene fichas
    @Test
    public void bolsaNuevaEstaVacia() {
        Bolsa bolsa = new Bolsa();
        assertTrue(bolsa.estaVacia()); // la bolsa arranca vacia
    }

    // si meto una ficha y la saco me devuelve esa misma y la bolsa queda vacia
    @Test
    public void sacarDevuelveLaFichaAgregada() throws Exception
    {
        Bolsa bolsa = new Bolsa();
        Ficha ficha = new Ficha("A", 1);
        bolsa.agregarFicha(ficha);
        Ficha sacada = bolsa.sacarFicha();
        assertEquals(ficha, sacada); // la que saque seria la misma que meti
        assertTrue(bolsa.estaVacia()); // la bolsa quedo vacia
    }

    // al llenar la bolsa tiene que tener las 98 fichas de letras
    @Test
    public void llenarCargaNoventaYOchoFichas() throws Exception
    {
        Bolsa bolsa = new Bolsa();
        bolsa.llenar();
        assertEquals(98, bolsa.cantidadDeFichas());
    }
}