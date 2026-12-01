package scrabble.observer;

// Codigo del profe copiado tal cual del repositorio de la catedra
// Patron Observer el OBSERVADOR Cuando el observado cambia le llama a actualizar fuente evento.

@FunctionalInterface
public interface IObservador {
    void actualizar(IObservable fuente, Object evento);
}
