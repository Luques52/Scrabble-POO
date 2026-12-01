package scrabble.modelo;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.io.IOException;

public class Diccionario {
    // creo el atributo para las palabras
    private Set<String> palabras;

    // creo el constructor arrancando con el set vacio
    public Diccionario()
    {
        this.palabras = new HashSet<>();
    }

    // agrega una palabra al diccionario y la guardo en mayúsculas para que coincida con el archivo
    public void agregarPalabra(String palabra)
    {
        this.palabras.add(palabra.toUpperCase());
    }

    // devuelve true si la palabra existe en el diccionario no importa si viene en minúsculas
    public boolean existe(String palabra)
    {
        return this.palabras.contains(palabra.toUpperCase());
    }

    // carga en el diccionario todas las palabras de un archivo de texto una palabra por línea
    // lanza la excepcion si el archivo no existe o no se puede leer
    public void cargarDesdeArchivo(String ruta) throws IOException
    {
        // leo el archivo entero cada línea es una palabra
        List<String> lineas = Files.readAllLines(Path.of(ruta));

        // agrego cada palabra al diccionario
        for (String linea : lineas)
        {
            this.palabras.add(linea.toUpperCase());
        }
    }
}
