package scrabble.modelo;

public class Casilla {
    // Creo los atributos
    private TipoCasilla tipo;
    private Ficha ficha;
    // Creo el constructor y ficha va en null para que quede claro que arranca vacia
    public Casilla(TipoCasilla tipo)
    {
        this.tipo = tipo;
        this.ficha = null;
    }

    // devuelve true si la casilla tiene una ficha encima
    public boolean estaOcupada()
    {
        if (this.ficha != null)
        {
            return true;
        }
        // si no entra dentro del if devuelve falso directamente
        return false;
    }
    // lo que hace es colocar un ficha en la casilla y si la casilla ya esta llena lanza un Exception
    public void colocarFicha(Ficha ficha) throws CasillaOcupadaException
    {
        // Si esta ocupada
        if (this.estaOcupada())
        {
            throw new CasillaOcupadaException();
        }
        // Si no esta ocupada se guarda la ficha
        this.ficha = ficha;
    }

    // devuelve cuántos puntos aporta esta casilla aplicando solo el multiplicador de letra
    public int calcularValor()
    {
        // si la casilla está vacía, no aporta puntos
        if (!this.estaOcupada())
        {
            return 0;
        }

        //  si es doble letra el valor de la ficha se multiplica por 2
        if (this.tipo == TipoCasilla.DOBLE_LETRA)
        {
            return this.ficha.getValor() * 2;
        }

        // si es triple letra el valor de la ficha se multiplica por 3
        if (this.tipo == TipoCasilla.TRIPLE_LETRA)
        {
            return this.ficha.getValor() * 3;
        }

        //  cualquier otro tipo seria el valor de la ficha tal cual
        return this.ficha.getValor();
    }

    // Devuelve el tipo de casilla
    public TipoCasilla getTipo()
    {
        return this.tipo;
    }

    // Devuelve la ficha
    public Ficha getFicha()
    {
        return this.ficha;
    }
}
