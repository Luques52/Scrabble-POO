package scrabble.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Atril {
    // atributo las fichas que van en el atril
    private List<Ficha> fichas;

    // constructor que crea el atril con vacio
    public Atril()
    {
        this.fichas = new ArrayList<>();
    }

    // devuelve true si el atril ya tiene 7 fichas
    public boolean estaLleno()
    {
        if (this.fichas.size() == 7)
        {
            return true;
        }
        return false;
    }

    // agrega una ficha al atril y lanza una excepcion si el atril ya tiene 7
    public void agregarFicha(Ficha ficha) throws AtrilLlenoException
    {
        // Si esta lleno
        if (this.estaLleno())
        {
            throw new AtrilLlenoException();
        }
        // Si no esta lleno se guarda la ficha
        this.fichas.add(ficha);
    }

    // busca en el atril una ficha con esa letra y devuelve null si no hay ninguna
    private Ficha buscarFicha(String letra)
    {
        for (Ficha ficha : this.fichas)
        {
            if (ficha.getLetra().equals(letra))
            {
                return ficha;
            }
        }
        return null;
    }

    // saca del atril una ficha con esa letra y la devuelve
    // lanza la excepcion si el jugador no tiene esa letra
    public Ficha sacarFicha(String letra) throws FichaNoEncontradaException
    {
        // busco la ficha en el atril
        Ficha ficha = this.buscarFicha(letra);

        // si no la encontré el jugador no tiene esa letra y salta la excepcion
        if (ficha == null)
        {
            throw new FichaNoEncontradaException();
        }

        // si la encontré se saca de la lista y la devuelvo
        this.fichas.remove(ficha);
        return ficha;
    }

    // devuelve cuántas fichas quedan en el atril
    public int cantidadDeFichas()
    {
        return this.fichas.size();
    }

    // devuelve las fichas del atril para mostrarlas de solo lectura
    public List<Ficha> getFichas()
    {
        return Collections.unmodifiableList(this.fichas);
    }
}
