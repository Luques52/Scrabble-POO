package scrabble.modelo;

import scrabble.observer.Observable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Partida extends Observable {
    // creo los atributos para la partida
    private List<Jugador> jugadores;
    private int turnoActual;
    private Diccionario diccionario;
    private Tablero tablero;
    private Bolsa bolsa;
    // cuántos jugadores pasaron seguidos (si pasan todos termina la partida)
    private int pasesSeguidos;

    // crea una partida con el diccionario ya cargado despues los demas atributos arrancan nuevos
    public Partida(Diccionario diccionario)
    {
        this.diccionario = diccionario;
        this.jugadores = new ArrayList<>();
        this.tablero = new Tablero();
        this.bolsa = new Bolsa();
        this.turnoActual = 0;
        this.pasesSeguidos = 0;
    }

    // agrega un jugador a la partida lanza PartidaLlenaException si ya hay 4
    public void agregarJugador(String nombre) throws PartidaLlenaException
    {
        // si ya hay 4 jugadores no entra otro
        if (this.jugadores.size() == 4)
        {
            throw new PartidaLlenaException();
        }
        // si hay lugar creo el jugador y lo agrego
        this.jugadores.add(new Jugador(nombre));
    }

    // le da fichas de la bolsa al jugador hasta que tenga 7 o hasta que la bolsa se vacíe
    private void reponerFichas(Jugador jugador) throws BolsaVaciaException, AtrilLlenoException
    {
        while (!jugador.getAtril().estaLleno() && !this.bolsa.estaVacia())
        {
            jugador.getAtril().agregarFicha(this.bolsa.sacarFicha());
        }
    }

    // arranca la partida controla que haya al menos 2 jugadores llena la bolsa y le da 7 fichas a cada uno
    public void iniciar() throws PocosJugadoresException, FichaInvalidaException, BolsaVaciaException, AtrilLlenoException
    {
        // si hay menos de 2 jugadores, no se puede jugar
        if (this.jugadores.size() < 2)
        {
            throw new PocosJugadoresException();
        }

        // lleno la bolsa con las 98 fichas
        this.bolsa.llenar();

        // a cada jugador le reparto fichas hasta 7
        for (Jugador jugador : this.jugadores)
        {
          this.reponerFichas(jugador);
        }

        // aviso a los observadores que arrancó la partida
        this.notificarObservadores(Evento.PARTIDA_INICIADA);

    }

    // devuelve el jugador al que le toca jugar
    public Jugador getJugadorActual()
    {
        return this.jugadores.get(this.turnoActual);
    }

    // pasa el turno al siguiente jugador después del último vuelve al primero
    public void pasarTurno()
    {
        this.turnoActual = (this.turnoActual + 1) % this.jugadores.size();
    }



    // el jugador actual pasa su turno sin jugar
    public void pasar()
    {
        this.pasesSeguidos = this.pasesSeguidos + 1;
        this.pasarTurno();
        // aviso que cambió el turno
        this.notificarObservadores(Evento.TURNO_PASADO);
    }

    // el jugador actual juega una palabra la valida, coloca las fichas y suma los puntos
    // letras una ficha por elemento por ejemplo ["CH", "I", "C", "O"]
    public void jugarPalabra(List<String> letras, int fila, int columna, boolean horizontal)
            throws PalabraInvalidaException, AtrilLlenoException, FichaNoEncontradaException, PosicionInvalidaException, CasillaOcupadaException, BolsaVaciaException
    {
        // armo el texto de la palabra juntando las letras
        String palabra = "";
        for (String letra : letras)
        {
            palabra = palabra + letra;
        }

        // si la palabra no está en el diccionario la jugada no vale
        if (!this.diccionario.existe(palabra))
        {
            throw new PalabraInvalidaException();
        }

        // recorro las posiciones de la palabra y anoto qué letras tiene que poner el jugador
        List<String> letrasNuevas = new ArrayList<>();
        boolean pasaPorElCentro = false;
        for (int i = 0; i < letras.size(); i++)
        {
            // calculo la posición igual que en el tablero
            int f = fila;
            int c = columna;
            if (horizontal)
            {
                c = columna + i;
            }
            else
            {
                f = fila + i;
            }
            // anoto si alguna letra de la palabra cae en el centro
            if (f == 7 && c == 7)
            {
                pasaPorElCentro = true;
            }

            // si la palabra se sale del tablero la jugada no vale
            if (!this.tablero.posicionValida(f, c))
            {
                throw new PalabraInvalidaException();
            }

            Casilla casilla = this.tablero.getCasilla(f, c);
            if (casilla.estaOcupada())
            {
                // ya hay una ficha tiene que ser la misma letra que dice el jugador
                if (!casilla.getFicha().getLetra().equals(letras.get(i)))
                {
                    throw new PalabraInvalidaException();
                }
            }
            else
            {
                // está vacía esta letra la tiene que poner el jugador
                letrasNuevas.add(letras.get(i));
            }
        }

        // la primera jugada tiene que pasar por el centro
        // las siguientes tienen que usar al menos una ficha que ya esté en el tablero
        boolean esPrimeraJugada = !this.tablero.getCasilla(7, 7).estaOcupada();
        if (esPrimeraJugada && !pasaPorElCentro)
        {
            throw new PalabraInvalidaException();
        }
        if (!esPrimeraJugada && letrasNuevas.size() == letras.size())
        {
            throw new PalabraInvalidaException();
        }

        // la jugada tiene que poner al menos una ficha nueva
        if (letrasNuevas.isEmpty())
        {
            throw new PalabraInvalidaException();
        }

        // saco del atril del jugador las fichas que va a poner
        Atril atril = this.getJugadorActual().getAtril();
        List<Ficha> fichasSacadas = new ArrayList<>();
        try
        {
            for (String letra : letrasNuevas)
            {
                // saco la ficha y la anoto para poder devolverla si algo sale mal
                fichasSacadas.add(atril.sacarFicha(letra));
            }
        }
        catch (FichaNoEncontradaException e)
        {
            // al jugador le falta alguna letra le devuelvo las que ya le saqué
            for (Ficha ficha : fichasSacadas)
            {
                atril.agregarFicha(ficha);
            }
            throw e;   // y aviso que la jugada no vale
        }

        // coloco las fichas nuevas en las casillas vacíasen orden
        int siguiente = 0;   // cuál de las fichas sacadas toca poner
        for (int i = 0; i < letras.size(); i++)
        {
            int f = fila;
            int c = columna;
            if (horizontal)
            {
                c = columna + i;
            }
            else
            {
                f = fila + i;
            }

            // solo pongo ficha donde está vacío las ocupadas ya tenían su letra
            if (!this.tablero.getCasilla(f, c).estaOcupada())
            {
                this.tablero.colocarFicha(fichasSacadas.get(siguiente), f, c);
                siguiente++;
            }
        }

        // calculo los puntos de la palabra y le sumo 50 si usó las 7 fichas
        int puntos = this.tablero.calcularPuntaje(fila, columna, horizontal, letras.size());
        if (fichasSacadas.size() == 7)
        {
            puntos = puntos + 50;

        }

        // le sumo los puntos al jugador le repongo fichas y paso el turno
        this.getJugadorActual().sumarPuntos(puntos);
        this.reponerFichas(this.getJugadorActual());
        // jugó una palabra se corta la racha de pases
        this.pasesSeguidos = 0;
        this.pasarTurno();
        // aviso que se jugó una palabra
        this.notificarObservadores(Evento.PALABRA_JUGADA);


    }


    // devuelve true si la partida terminó
    public boolean terminoPartida()
    {
        // pasaron todos los jugadores seguidos
        if (this.pasesSeguidos == this.jugadores.size())
        {
            return true;
        }
        // la bolsa está vacía y algún jugador se quedó sin fichas
        if (this.bolsa.estaVacia())
        {
            for (Jugador jugador : this.jugadores)
            {
                if (jugador.getAtril().cantidadDeFichas() == 0)
                {
                    return true;
                }
            }
        }
        // si no pasó ninguna de las dos, se sigue jugando
        return false;
    }

    // el jugador actual cambia las fichas que elige por otras de la bolsa
    // solo se puede si en la bolsa quedan al menos 7 fichas
    public void cambiarFichas(List<String> letras)
            throws CambioInvalidoException, FichaNoEncontradaException, AtrilLlenoException, BolsaVaciaException
    {
        // si en la bolsa quedan menos de 7 no se puede cambiar
        if (this.bolsa.cantidadDeFichas() < 7)
        {
            throw new CambioInvalidoException();
        }

        // saco del atril las fichas que quiere cambiar si le falta alguna le devuelvo las que saqué
        Atril atril = this.getJugadorActual().getAtril();
        List<Ficha> fichasSacadas = new ArrayList<>();
        try
        {
            for (String letra : letras)
            {
                fichasSacadas.add(atril.sacarFicha(letra));
            }
        }
        catch (FichaNoEncontradaException e)
        {
            for (Ficha ficha : fichasSacadas)
            {
                atril.agregarFicha(ficha);
            }
            throw e;
        }

        // primero le doy fichas nuevas y después devuelvo las viejas a la bolsa
        this.reponerFichas(this.getJugadorActual());
        for (Ficha ficha : fichasSacadas)
        {
            this.bolsa.agregarFicha(ficha);   // la devuelvo a la bolsa
        }

        // cambiar cuenta como jugada: se corta la racha de pases y pasa el turno
        this.pasesSeguidos = 0;
        this.pasarTurno();
        // aviso que cambió el turno
        this.notificarObservadores(Evento.TURNO_PASADO);
    }

    // devuelve el tablero
    public Tablero getTablero()
    {
        return this.tablero;
    }

    // devuelve los jugadores de solo lectura
    public List<Jugador> getJugadores()
    {
        return Collections.unmodifiableList(this.jugadores);
    }

}
