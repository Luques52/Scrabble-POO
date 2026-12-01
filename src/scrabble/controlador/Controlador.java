package scrabble.controlador;

import scrabble.modelo.*;
import scrabble.observer.IObservable;
import scrabble.observer.IObservador;
import scrabble.vista.IVista;

import java.util.List;

// controlador del MVC recibe los pedidos de la vista se los pasa a la partida
// y como observa a la partida cuando ella avisa un cambio le dice a la vista qué mostrar
public class Controlador implements IObservador {

    private final Partida partida;
    private IVista vista;

    public Controlador(Partida partida, IVista vista)
    {
        this.partida = partida;
        this.vista = vista;
        vista.setControlador(this);
        partida.agregarObservador(this);
    }

    // la partida me avisa que algo cambió según el evento le digo a la vista qué mostrar
    @Override
    public void actualizar(IObservable fuente, Object evento)
    {
        switch ((Evento) evento)
        {
            case PARTIDA_INICIADA:
                this.vista.mostrarTablero(this.partida.getTablero());
                this.vista.mostrarTurno(this.partida.getJugadorActual(), this.partida.getJugadores());
                break;
            case PALABRA_JUGADA:
                this.vista.mostrarTablero(this.partida.getTablero());
                this.vista.mostrarTurno(this.partida.getJugadorActual(), this.partida.getJugadores());
                break;
            case TURNO_PASADO:
                this.vista.mostrarTurno(this.partida.getJugadorActual(), this.partida.getJugadores());
                break;
        }
        // después de cada jugada me fijo si terminó la partida
        if (this.partida.terminoPartida())
        {
            this.vista.mostrarFinDePartida(this.partida.getJugadores());
        }
    }

    // el jugador quiere jugar una palabra se lo pido a la partida y si algo sale mal aviso el error
    public void jugarPalabra(List<String> letras, int fila, int columna, boolean horizontal)
    {
        try
        {
            this.partida.jugarPalabra(letras, fila, columna, horizontal);
        }
        catch (PalabraInvalidaException e)
        {
            this.vista.mostrarError("La palabra no es válida: no existe, se sale del tablero o no se conecta.");
        }
        catch (FichaNoEncontradaException e)
        {
            this.vista.mostrarError("No tenés las fichas para formar esa palabra.");
        }
        catch (Exception e)
        {
            this.vista.mostrarError("No se pudo jugar la palabra.");
        }
    }

    // agrega un jugador a la partida
    public void agregarJugador(String nombre)
    {
        try
        {
            this.partida.agregarJugador(nombre);
        }
        catch (PartidaLlenaException e)
        {
            this.vista.mostrarError("Ya hay 4 jugadores.");
        }
    }

    // arranca la partida (reparte fichas y avisa a la vista)
    public void iniciarPartida()
    {
        try
        {
            this.partida.iniciar();
        }
        catch (PocosJugadoresException e)
        {
            this.vista.mostrarError("Se necesitan al menos 2 jugadores.");
        }
        catch (Exception e)
        {
            this.vista.mostrarError("No se pudo iniciar la partida.");
        }
    }

    // el jugador actual pasa su turno
    public void pasar()
    {
        this.partida.pasar();
    }

    // el jugador actual cambia las fichas que elige por otras de la bolsa
    public void cambiarFichas(List<String> letras)
    {
        try
        {
            this.partida.cambiarFichas(letras);
        }
        catch (CambioInvalidoException e)
        {
            this.vista.mostrarError("No se puede cambiar: quedan menos de 7 fichas en la bolsa.");
        }
        catch (FichaNoEncontradaException e)
        {
            this.vista.mostrarError("No tenés esas fichas para cambiar.");
        }
        catch (Exception e)
        {
            this.vista.mostrarError("No se pudieron cambiar las fichas.");
        }
    }

    // la vista pregunta si terminó la partida (para dejar de pedir jugadas)
    public boolean terminoPartida()
    {
        return this.partida.terminoPartida();
    }

}


