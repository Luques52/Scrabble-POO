package scrabble.vista;

import scrabble.controlador.Controlador;
import scrabble.modelo.Casilla;
import scrabble.modelo.Ficha;
import scrabble.modelo.Jugador;
import scrabble.modelo.Tablero;
import scrabble.modelo.TipoCasilla;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// vista de consola dibuja el tablero y el atril con texto y le pide las jugadas al usuario
// no sabe nada de las reglas del juego todo lo que el usuario pide se lo pasa al controlador
public class VistaConsola implements IVista {

    private Controlador controlador;
    private Scanner stdin;

    // crea la vista con un Scanner para leer lo que escribe el usuario
    public VistaConsola()
    {
        this.stdin = new Scanner(System.in);
    }

    // guarda el controlador para poder pedirle cosas
    @Override
    public void setControlador(Controlador controlador)
    {
        this.controlador = controlador;
    }

    // arranca el juego: pide los nombres, inicia la partida y pide jugadas hasta que termine
    @Override
    public void iniciar()
    {
        System.out.println("=== SCRABBLE ===");
        System.out.println("Ingresá los nombres de los jugadores (de 2 a 4). Dejá vacío y Enter para empezar.");
        int cantidad = 0;
        while (cantidad < 4)
        {
            System.out.print("Jugador " + (cantidad + 1) + ": ");
            String nombre = this.stdin.nextLine().trim();
            if (nombre.isEmpty())
            {
                if (cantidad >= 2)
                {
                    break;
                }
                System.out.println("Faltan jugadores: tiene que haber al menos 2.");
            }
            else
            {
                this.controlador.agregarJugador(nombre);
                cantidad = cantidad + 1;
            }
        }

        // al iniciar, la partida avisa y el controlador me pide mostrar el tablero y el turno
        this.controlador.iniciarPartida();

        // pido jugadas mientras la partida no termine
        while (!this.controlador.terminoPartida())
        {
            this.pedirJugada();
        }
    }

    // muestra el menú del turno y le pasa al controlador lo que eligió el jugador
    private void pedirJugada()
    {
        System.out.println();
        System.out.println("1) Jugar palabra   2) Pasar   3) Cambiar fichas");
        System.out.print("Opción: ");
        String opcion = this.stdin.nextLine().trim();

        if (opcion.equals("1"))
        {
            System.out.print("Letras separadas por espacio (ej: C A S A o CH I C O): ");
            List<String> letras = this.leerLetras();
            int fila = this.leerNumero("Fila donde empieza (0 a 14): ");
            int columna = this.leerNumero("Columna donde empieza (0 a 14): ");
            System.out.print("Dirección (H = horizontal, V = vertical): ");
            boolean horizontal = this.stdin.nextLine().trim().toUpperCase().startsWith("H");
            this.controlador.jugarPalabra(letras, fila, columna, horizontal);
        }
        else if (opcion.equals("2"))
        {
            this.controlador.pasar();
        }
        else if (opcion.equals("3"))
        {
            System.out.print("Letras a cambiar separadas por espacio: ");
            this.controlador.cambiarFichas(this.leerLetras());
        }
        else
        {
            this.mostrarError("Opción inválida.");
        }
    }

    // lee una línea como "c a s a" y la convierte en la lista ["C", "A", "S", "A"]
    private List<String> leerLetras()
    {
        List<String> letras = new ArrayList<>();
        for (String parte : this.stdin.nextLine().trim().split("\\s+"))
        {
            if (!parte.isEmpty())
            {
                letras.add(parte.toUpperCase());
            }
        }
        return letras;
    }

    // pide un número; si el usuario escribe algo que no es número, lo vuelve a pedir
    private int leerNumero(String mensaje)
    {
        while (true)
        {
            System.out.print(mensaje);
            try
            {
                return Integer.parseInt(this.stdin.nextLine().trim());
            }
            catch (NumberFormatException e)
            {
                System.out.println("Tiene que ser un número.");
            }
        }
    }

    // dibuja el tablero: las fichas con su letra y las casillas vacías con su tipo
    // (. normal, d doble letra, t triple letra, D doble palabra, T triple palabra)
    @Override
    public void mostrarTablero(Tablero tablero)
    {
        System.out.println();
        // encabezado con los números de columna
        System.out.print("    ");
        for (int columna = 0; columna < 15; columna++)
        {
            System.out.print(String.format("%3d", columna));
        }
        System.out.println();

        for (int fila = 0; fila < 15; fila++)
        {
            System.out.print(String.format("%3d ", fila));
            for (int columna = 0; columna < 15; columna++)
            {
                Casilla casilla = tablero.getCasilla(fila, columna);
                String texto;
                if (casilla.estaOcupada())
                {
                    texto = casilla.getFicha().getLetra();
                }
                else
                {
                    texto = this.simboloDe(casilla.getTipo());
                }
                System.out.print(String.format("%3s", texto));
            }
            System.out.println();
        }
        System.out.println("Referencias: . normal | d doble letra | t triple letra | D doble palabra | T triple palabra");
    }

    // devuelve el símbolo con el que se dibuja cada tipo de casilla vacía
    private String simboloDe(TipoCasilla tipo)
    {
        switch (tipo)
        {
            case DOBLE_LETRA:
                return "d";
            case TRIPLE_LETRA:
                return "t";
            case DOBLE_PALABRA:
                return "D";
            case TRIPLE_PALABRA:
                return "T";
            default:
                return ".";
        }
    }

    // muestra los puntajes, de quién es el turno y su atril (letra y valor de cada ficha)
    @Override
    public void mostrarTurno(Jugador jugadorActual, List<Jugador> jugadores)
    {
        System.out.println();
        System.out.println("--- Puntajes ---");
        for (Jugador jugador : jugadores)
        {
            System.out.println(jugador.getNombre() + ": " + jugador.getPuntaje());
        }
        System.out.println();
        System.out.println("Turno de " + jugadorActual.getNombre());
        System.out.print("Tu atril: ");
        for (Ficha ficha : jugadorActual.getAtril().getFichas())
        {
            System.out.print("[" + ficha.getLetra() + " " + ficha.getValor() + "] ");
        }
        System.out.println();
    }

    // muestra un mensaje de error que le manda el controlador
    @Override
    public void mostrarError(String mensaje)
    {
        System.out.println("ERROR: " + mensaje);
    }

    // muestra que terminó la partida con los puntajes finales
    @Override
    public void mostrarFinDePartida(List<Jugador> jugadores)
    {
        System.out.println();
        System.out.println("=== FIN DE LA PARTIDA ===");
        for (Jugador jugador : jugadores)
        {
            System.out.println(jugador.getNombre() + ": " + jugador.getPuntaje() + " puntos");
        }
    }
}
