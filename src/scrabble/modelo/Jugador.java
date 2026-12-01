package scrabble.modelo;

public class Jugador {
    // atributos del jugador
    private String nombre;
    private int puntaje;
    private Atril atril;

    // crea un jugador con su nombre su puntaje en 0 y un atril vacio
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.atril = new Atril();
        this.puntaje = 0;
    }

    // devuelve el nombre del jugador
    public String getNombre() {
        return this.nombre;
    }

    // devuelve el puntaje del jugador
    public int getPuntaje() {
        return this.puntaje;
    }

    // devuelve el atril del jugador
    public Atril getAtril()
    {
        return this.atril;
    }

    // suma puntos al puntaje del jugador
    public void sumarPuntos(int puntos)
    {
        this.puntaje = this.puntaje + puntos;
    }
}
