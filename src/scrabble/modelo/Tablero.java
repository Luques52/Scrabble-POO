package scrabble.modelo;

public class Tablero {
    // creo el atributo de las grillas para las casillas del tablero
    private Casilla[][] casillas;

    // mapa del tablero oficial: T triple palabra, D doble palabra, t triple letra, d doble letra, . normal
    private static final String[] MAPA = {
            "T..d...T...d..T",
            ".D...t...t...D.",
            "..D...d.d...D..",
            "d..D...d...D..d",
            "....D.....D....",
            ".t...t...t...t.",
            "..d...d.d...d..",
            "T..d...D...d..T",   // fila 7: el centro [7][7] es la D seria la estrella de inicio
            "..d...d.d...d..",
            ".t...t...t...t.",
            "....D.....D....",
            "d..D...d...D..d",
            "..D...d.d...D..",
            ".D...t...t...D.",
            "T..d...T...d..T"
    };

    // constructor crea el tablero de 15x15 con el tipo de casilla segun el mapa oficial
    public Tablero() {
        // creo la grilla con 225 posiciones en null
        this.casillas = new Casilla[15][15];

        // recorro cada fila y cada columna para poner una casilla en cada lugar
        for (int fila = 0; fila < 15; fila++) {
            for (int columna = 0; columna < 15; columna++) {
                // leo el caracter del mapa y lo traduzco a un tipo y creo la casilla de ese tipo
                this.casillas[fila][columna] = new Casilla(this.tipoSegunMapa(MAPA[fila].charAt(columna)));
            }
        }

    }

    // traduce un carácter del mapa al tipo de casilla que le corresponde
    private TipoCasilla tipoSegunMapa(char letra)
    {
        if (letra == 'T')
        {
            return TipoCasilla.TRIPLE_PALABRA;
        }
        if (letra == 'D')
        {
            return TipoCasilla.DOBLE_PALABRA;
        }
        if (letra == 't')
        {
            return TipoCasilla.TRIPLE_LETRA;
        }
        if (letra == 'd')
        {
            return TipoCasilla.DOBLE_LETRA;
        }

        return TipoCasilla.NORMAL;

    }

    // devuelve la casilla en esa fila y columna
    public Casilla getCasilla(int fila, int columna)
    {
        return this.casillas[fila][columna];
    }

    // devuelve true si la fila y la columna están dentro del tablero (de 0 a 14)
    public boolean posicionValida(int fila, int columna)
    {
        return fila >= 0 && fila <= 14 && columna >= 0 && columna <= 14;
    }

    // coloca una ficha en esa posición del tablero
    // lanza la excepcion de posicion invalida si la posición no existe
    // lanza la excepcion de casilla ocupada si la casilla ya tiene ficha eso controla la casilla
    public void colocarFicha(Ficha ficha, int fila, int columna) throws PosicionInvalidaException, CasillaOcupadaException
    {
        // si la posición no existe no se puede colocar
        if (!this.posicionValida(fila, columna))
        {
            throw new PosicionInvalidaException();
        }
        // le pido a la casilla que coloque la ficha ella controla si está ocupada
        this.casillas[fila][columna].colocarFicha(ficha);
    }

    // arma el texto de la palabra que está en el tablero letra por letra
    public String leerPalabra(int fila, int columna, boolean horizontal, int largo)
    {
        String palabra = "";
        for (int i = 0; i < largo; i++)
        {
            // calculo la posición de la letra número i
            int f = fila;
            int c = columna;
            if (horizontal)
            {
                c = columna + i;   // horizontal avanza la columna
            }
            else
            {
                 f = fila + i; // vertical avanza la fila
            }
            // agrego la letra de la ficha de esa casilla al final del texto
            palabra = palabra + this.casillas[f][c].getFicha().getLetra();
        }
        return palabra;
    }

    // calcula los puntos de una palabra suma el valor de cada casilla junto a su multiplicador de letra
    // y después aplica los multiplicadores de palabra
    public int calcularPuntaje(int fila, int columna, boolean horizontal, int largo)
    {
        int suma = 0;
        int multiplicadorPalabra = 1;   // arranca en 1 asi si no hay casillas de palabra no cambia nada

        for (int i = 0; i < largo; i++)
        {
            // calculo la posición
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
            Casilla casilla = this.casillas[f][c];

            // sumo lo que aporta la casilla
            suma = suma + casilla.calcularValor();

            // si es de palabra acumulo el multiplicador
            if (casilla.getTipo() == TipoCasilla.DOBLE_PALABRA)
            {
                multiplicadorPalabra = multiplicadorPalabra * 2;
            }
            if (casilla.getTipo() == TipoCasilla.TRIPLE_PALABRA)
            {
                multiplicadorPalabra = multiplicadorPalabra * 3;
            }
        }
        return suma * multiplicadorPalabra;
    }
}
