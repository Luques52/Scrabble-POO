package scrabble.observer;

// Código del profe copiado tal cual del repositorio de la cátedra.
// Patrón Observer el OBSERVADO. Los observadores se registran agregarObservador y él les avisa cuando cambia.

public interface IObservable {
    void agregarObservador(IObservador observador);

    void removerObservador(IObservador observador);

    void notificarObservadores(Object evento);
    void notificarObservadores();
}
