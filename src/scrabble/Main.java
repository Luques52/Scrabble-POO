package scrabble;

import scrabble.controlador.Controlador;
import scrabble.modelo.Diccionario;
import scrabble.modelo.Partida;
import scrabble.vista.IVista;
import scrabble.vista.VistaConsola;

import java.io.IOException;

// punto de entrada: arma el MVC (modelo, vista y controlador) y arranca el juego
public class Main {
    public static void main(String[] args)
    {
        // cargo el diccionario desde el archivo (si no está, no se puede jugar)
        Diccionario diccionario = new Diccionario();
        try
        {
            diccionario.cargarDesdeArchivo("datos/palabras.txt");
        }
        catch (IOException e)
        {
            System.out.println("No se pudo cargar el diccionario (datos/palabras.txt).");
            return;
        }

        // armo el MVC: el controlador conecta la partida con la vista
        Partida partida = new Partida(diccionario);
        IVista vista = new VistaConsola();
        new Controlador(partida, vista);

        // arranco el juego
        vista.iniciar();
    }
}
