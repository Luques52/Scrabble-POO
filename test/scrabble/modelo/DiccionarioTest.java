package scrabble.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiccionarioTest {

    // cargando el archivo real una palabra con plural como "casas" tiene que existir
    @Test
    public void cargaElArchivoYEncuentraCasas() throws Exception
    {
        Diccionario diccionario = new Diccionario();
        diccionario.cargarDesdeArchivo("datos/palabras.txt");
        assertTrue(diccionario.existe("casas"));
    }
    // si pregunto por una palabra que no esta en el diccionario y si existe devuelve false
    @Test
    public void palabraInventadaNoExiste() throws Exception
    {
        Diccionario diccionario = new Diccionario();
        diccionario.agregarPalabra("GATO");
        assertFalse(diccionario.existe("XYZQ"));
    }
}
