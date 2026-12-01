package scrabble.observer;

// Codigo del profe copiado tal cual del repositorio de la catedra
// Patrón Observer el OBSERVADO. Los observadores se registran agregarObservador y el les avisa cuando cambia

public interface IObservable {
    void agregarObservador(IObservador observador);

    void removerObservador(IObservador observador);

    void notificarObservadores(Object evento);
    void notificarObservadores();
}
