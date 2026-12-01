package scrabble.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Bolsa {
    // atributo las fichas que quedan en la bolsa
    private List<Ficha> fichas;

    // constructor crea la bolsa con la lista vacía
    public Bolsa()
    {
        this.fichas = new ArrayList<>();
    }

    // devuelve true si no quedan fichas en la bolsa
    public boolean estaVacia()
    {
        return this.fichas.isEmpty();
    }

    // agrega una ficha a la bolsa al llenarla o cuando un jugador cambia fichas
    public void agregarFicha(Ficha ficha)
    {
        this.fichas.add(ficha);
    }

    // saca una ficha al azar de la bolsa y la devuelve
    // lanza el Exception si no quedan fichas
    public Ficha sacarFicha() throws BolsaVaciaException
    {
        // si no quedan fichas no se puede sacar ninguna
        if (this.estaVacia())
        {
            throw new BolsaVaciaException();
        }

        // elijo una posición al azar entre 0 y las fichas que quedan - 1 porque las posiciones arrancan en 0
        Random random = new Random();
        int posicion = random.nextInt(this.fichas.size());

        // saco la ficha de esa posición remove lo que hace es quitarla de la lista y la devuelve
        return this.fichas.remove(posicion);
    }

    // agrega a la bolsa la cantidad de fichas iguales con esa letra y ese valor
    private void agregarFichas(String letra, int valor, int cantidad) throws FichaInvalidaException
    {
        for (int i = 0; i < cantidad; i++)
        {
            Ficha ficha = new Ficha(letra, valor);
            this.fichas.add(ficha);
        }
    }

    // llena la bolsa con las fichas del Scrabble en español
    public void llenar() throws FichaInvalidaException
    {
        // letras que valen 1
        this.agregarFichas("A", 1, 12);
        this.agregarFichas("E", 1, 12);
        this.agregarFichas("O", 1, 9);
        this.agregarFichas("I", 1, 6);
        this.agregarFichas("S", 1, 6);
        this.agregarFichas("N", 1, 5);
        this.agregarFichas("R", 1, 5);
        this.agregarFichas("U", 1, 5);
        this.agregarFichas("L", 1, 4);
        this.agregarFichas("T", 1, 4);
        // letras que valen 2
        this.agregarFichas("D", 2, 5);
        this.agregarFichas("G", 2, 2);
        // letras que valen 3
        this.agregarFichas("C", 3, 4);
        this.agregarFichas("B", 3, 2);
        this.agregarFichas("M", 3, 2);
        this.agregarFichas("P", 3, 2);
        // letras que valen 4
        this.agregarFichas("H", 4, 2);
        this.agregarFichas("F", 4, 1);
        this.agregarFichas("V", 4, 1);
        this.agregarFichas("Y", 4, 1);
        // letras que valen 5
        this.agregarFichas("CH", 5, 1);
        this.agregarFichas("Q", 5, 1);
        // letras que valen 8
        this.agregarFichas("J", 8, 1);
        this.agregarFichas("LL", 8, 1);
        this.agregarFichas("Ñ", 8, 1);
        this.agregarFichas("RR", 8, 1);
        this.agregarFichas("X", 8, 1);
        // letras que valen 10
        this.agregarFichas("Z", 10, 1);
    }

    // devuelve cuántas fichas quedan en la bolsa
    public int cantidadDeFichas()
    {
        return this.fichas.size();
    }
}
