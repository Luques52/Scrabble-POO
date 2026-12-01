package scrabble.modelo;

public class Ficha {
    // Definiendo los atributos
    private String letra;
    private int valor;
    // creo el constructor con la ficha con su letra y el valor y lanzo un FichaInvalidaException por si la letra en null
    // o el valor es negativo
    public Ficha(String letra, int valor) throws FichaInvalidaException
    {
        if (letra == null || valor < 0)
        {
            throw new FichaInvalidaException();
        }
        // si los datos son validos los guardo en los atributos
        this.letra = letra;
        this.valor = valor;

    }

    // devuelve la letra
    public String getLetra()
    {
        return this.letra;
    }
    // devuelve los puntos que vale
    public int getValor()
    {
        return this.valor;
    }
}

