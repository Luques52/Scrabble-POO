# Scrabble - TP Final POO

Mateo Luques - UNLu 2026 - Programación Orientada a Objetos

Scrabble en español para 2 a 4 jugadores, con vista de consola, hecho con MVC y Observer.

## Cómo ejecutarlo

1. Abrir la carpeta del proyecto en IntelliJ (JDK 17 o superior).
2. Ejecutar `src/scrabble/Main.java`.
3. Escribir los nombres de los jugadores (de 2 a 4) y dejar uno vacío para empezar.
4. En cada turno: `1` jugar palabra, `2` pasar, `3` cambiar fichas.
   - Las letras se escriben separadas por espacio, por ejemplo `C A S A` o `CH I C O`.
   - La primera palabra tiene que pasar por el centro (fila 7, columna 7).

Los tests están en `test/` (JUnit 5).

## Diagrama de clases

```mermaid
classDiagram
direction TB

class IObservable {
  <<interface>>
  +agregarObservador(IObservador)
  +removerObservador(IObservador)
  +notificarObservadores(Object)
}
class IObservador {
  <<interface>>
  +actualizar(IObservable, Object)
}
class Observable {
  <<abstract>>
  #List~IObservador~ observadores
}
IObservable <|.. Observable
Observable --> IObservador

class Partida {
  -List~Jugador~ jugadores
  -int turnoActual
  -int pasesSeguidos
  +agregarJugador(String)
  +iniciar()
  +jugarPalabra(List~String~, int, int, boolean)
  +pasar()
  +cambiarFichas(List~String~)
  +terminoPartida() boolean
  +getJugadorActual() Jugador
  +getTablero() Tablero
  +getJugadores() List~Jugador~
  -reponerFichas(Jugador)
  -pasarTurno()
}
class Evento {
  <<enumeration>>
  PARTIDA_INICIADA
  PALABRA_JUGADA
  TURNO_PASADO
  PARTIDA_TERMINADA
}
class Jugador {
  -String nombre
  -int puntaje
  +sumarPuntos(int)
  +getAtril() Atril
}
class Atril {
  -List~Ficha~ fichas
  +agregarFicha(Ficha)
  +sacarFicha(String) Ficha
  +estaLleno() boolean
  +cantidadDeFichas() int
  +getFichas() List~Ficha~
  -buscarFicha(String) Ficha
}
class Bolsa {
  -List~Ficha~ fichas
  +llenar()
  +agregarFicha(Ficha)
  +sacarFicha() Ficha
  +estaVacia() boolean
  +cantidadDeFichas() int
  -agregarFichas(String, int, int)
}
class Tablero {
  -Casilla[][] casillas
  -String[] MAPA$
  +colocarFicha(Ficha, int, int)
  +leerPalabra(int, int, boolean, int) String
  +calcularPuntaje(int, int, boolean, int) int
  +posicionValida(int, int) boolean
  +getCasilla(int, int) Casilla
  -tipoSegunMapa(char) TipoCasilla
}
class Casilla {
  -TipoCasilla tipo
  -Ficha ficha
  +colocarFicha(Ficha)
  +estaOcupada() boolean
  +calcularValor() int
}
class TipoCasilla {
  <<enumeration>>
  NORMAL
  DOBLE_LETRA
  TRIPLE_LETRA
  DOBLE_PALABRA
  TRIPLE_PALABRA
}
class Ficha {
  -String letra
  -int valor
}
class Diccionario {
  -Set~String~ palabras
  +cargarDesdeArchivo(String)
  +agregarPalabra(String)
  +existe(String) boolean
}

class Controlador {
  -Partida partida
  -IVista vista
  +actualizar(IObservable, Object)
  +agregarJugador(String)
  +iniciarPartida()
  +jugarPalabra(List~String~, int, int, boolean)
  +pasar()
  +cambiarFichas(List~String~)
  +terminoPartida() boolean
}
class IVista {
  <<interface>>
  +setControlador(Controlador)
  +iniciar()
  +mostrarTablero(Tablero)
  +mostrarTurno(Jugador, List~Jugador~)
  +mostrarError(String)
  +mostrarFinDePartida(List~Jugador~)
}
class VistaConsola

Observable <|-- Partida
IObservador <|.. Controlador
IVista <|.. VistaConsola
Partida ..> Evento
Partida "1" --> "2..4" Jugador
Partida "1" --> "1" Tablero
Partida "1" --> "1" Bolsa
Partida "1" --> "1" Diccionario
Jugador "1" --> "1" Atril
Atril "1" --> "0..7" Ficha
Bolsa "1" --> "0..100" Ficha
Tablero "1" --> "225" Casilla
Casilla "1" --> "0..1" Ficha
Casilla --> TipoCasilla
Controlador --> Partida
Controlador --> IVista
VistaConsola --> Controlador
```

Las excepciones propias del modelo (todas `extends Exception`) no están en el diagrama para que se lea mejor:
`FichaInvalidaException`, `CasillaOcupadaException`, `BolsaVaciaException`, `AtrilLlenoException`,
`FichaNoEncontradaException`, `PosicionInvalidaException`, `PalabraInvalidaException`,
`PartidaLlenaException`, `PocosJugadoresException`, `CambioInvalidoException`.

## Responsabilidades

| Clase | Responsabilidad |
|---|---|
| `Ficha` | Conoce su letra y su valor. No cambia nunca (no tiene setters). La letra es `String` para poder tener las fichas CH, LL y RR |
| `Casilla` | Un lugar del tablero: sabe su tipo, si tiene ficha y cuánto aporta (aplica solo el multiplicador de letra) |
| `Tablero` | Grilla de 15x15 armada desde un mapa con las casillas oficiales. Coloca fichas, lee palabras y calcula el puntaje (suma las casillas y aplica los multiplicadores de palabra) |
| `Bolsa` | Las fichas que quedan (98 del Scrabble en español). Se sacan al azar |
| `Atril` | Hasta 7 fichas de un jugador. Busca y saca fichas por letra. Devuelve sus fichas de solo lectura |
| `Jugador` | Nombre, puntaje y su atril |
| `Diccionario` | Las palabras válidas en un `Set` (buscar es instantáneo). Se carga desde un archivo |
| `Partida` | Coordina el juego: jugadores, turnos, jugar palabra, pasar, cambiar fichas y fin. Es el **modelo** observable |
| `Controlador` | Observa a la partida y le dice a la vista qué mostrar. Recibe los pedidos de la vista, se los pasa a la partida y traduce las excepciones en mensajes |
| `IVista` / `VistaConsola` | Muestra el juego y pide las jugadas. No tiene reglas del juego |

## Decisiones de diseño

- **Puntaje (Tell, Don't Ask):** la casilla aplica el doble/triple de letra, el tablero suma y aplica el doble/triple de palabra, y la partida suma 50 si se usaron las 7 fichas.
- **Diccionario inyectado:** la partida recibe el diccionario ya cargado. En el juego se usa el archivo completo y en los tests uno con pocas palabras.
- **Las letras de una jugada se pasan como lista** (`["CH", "I", "C", "O"]`), así cada elemento es exactamente una ficha y no hay ambigüedad entre CH y C+H.
- **Si al jugador le falta una ficha**, la partida le devuelve al atril las que ya le había sacado (`try/catch`) y la jugada no cuenta.
- **Errores:** el modelo lanza excepciones propias y el controlador las convierte en mensajes para la vista. Así el modelo no depende de cómo se muestra el error.

## Reglas implementadas

- Tablero oficial de 15x15 con doble/triple letra y palabra.
- 98 fichas con las cantidades y valores del Scrabble en español (incluye CH, LL, RR y Ñ).
- Validación automática de palabras con el diccionario.
- La primera palabra pasa por el centro; las siguientes usan al menos una ficha del tablero.
- Bonus de 50 puntos por usar las 7 fichas.
- Pasar turno y cambiar fichas (solo si quedan 7 o más en la bolsa).
- Fin: cuando pasan todos seguidos, o la bolsa está vacía y un jugador se queda sin fichas.

## Pendientes

- Comodines (2 fichas en blanco de valor 0). La idea es una clase `Comodin extends Ficha` a la que se le asigna la letra al jugarla.
- Palabras cruzadas que se forman al costado de la jugada (hoy se puntúa solo la palabra principal).
- Los multiplicadores de una casilla deberían contar solo la primera vez que se usa.
- Restar al final los puntos de las fichas que le quedan a cada jugador.
- Red (RMI), segunda vista gráfica, persistencia y ranking (condición de promoción).

## Créditos

- `scrabble.observer` (`IObservable`, `IObservador`, `Observable`): código de la cátedra (Clase 10, chat MVC), usado tal cual.
- `datos/palabras.txt`: lista pública de palabras en español [an-array-of-spanish-words](https://github.com/words/an-array-of-spanish-words), pasada a mayúsculas y a una palabra por línea.
- Reglas: material de referencia de la planilla de sorteo de juegos (video "Cómo se juega - Scrabble").
