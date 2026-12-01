package scrabble.observer;

// Código del profe copiado tal cual del repositorio de la cátedra.
// Patrón Observer el OBSERVADOR. Cuando el observado cambia, le llama a actualizar fuente, evento.

@FunctionalInterface
public interface IObservador {
    void actualizar(IObservable fuente, Object evento);
}
