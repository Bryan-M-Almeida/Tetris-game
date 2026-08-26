# Tetris

<p align="center">
  <strong>Juego clásico de Tetris desarrollado en Java</strong>
</p>

<p align="center">
  Proyecto académico para la materia <strong>Programación I</strong>
</p>

---

## Descripción

Tetris es un juego clásico en el que el jugador debe controlar diferentes piezas que caen desde la parte superior del tablero.

El objetivo es organizar las piezas para completar líneas horizontales. Cuando una línea se completa, esta desaparece y el jugador obtiene puntos.

A medida que se eliminan más líneas, el nivel aumenta y las piezas comienzan a caer más rápidamente.

## Características

- Tablero de 20 filas × 10 columnas
- 7 piezas clásicas del Tetris
- Generación aleatoria de piezas
- Movimiento hacia la izquierda y derecha
- Rotación de piezas
- Caída automática
- Caída instantánea
- Detección de colisiones
- Eliminación de líneas completas
- Sistema de puntuación
- Sistema de niveles
- Aumento progresivo de la dificultad
- Detección de Game Over
- Reinicio de la partida

## Controles

|  Tecla  | Acción                         |
| :-----: | ------------------------------ |
|   `←`   | Mover hacia la izquierda       |
|   `→`   | Mover hacia la derecha         |
|   `↓`   | Acelerar la caída              |
|   `↑`   | Rotar la pieza                 |
| `SPACE` | Caída instantánea              |
|   `R`   | Reiniciar después de Game Over |

## Tecnologías utilizadas

- Java
- Java Swing
- JFrame
- JPanel
- Graphics
- Timer
- KeyListener

## Funcionamiento

### Tablero

El tablero está representado mediante una matriz bidimensional de 20 filas y 10 columnas:

```java
int[][] tablero = new int[FILAS][COLUMNAS];
```

Cada posición de la matriz representa una celda del tablero.

- `0` representa una celda vacía.
- Los valores del `1` al `7` representan los diferentes tipos de piezas.

### Piezas

El juego utiliza las siete piezas clásicas del Tetris:

- I
- J
- L
- O
- S
- T
- Z

Las piezas se almacenan mediante una matriz tridimensional. Cada pieza está formada por una matriz bidimensional que determina su forma.

### Colisiones

El método `colisiona()` verifica si una pieza puede ocupar una determinada posición del tablero.

Se comprueban principalmente:

1. Los límites laterales del tablero.
2. El límite inferior del tablero.
3. Las posiciones ocupadas por otras piezas.

Cuando una pieza no puede continuar descendiendo, se fija dentro del tablero.

### Eliminación de líneas

Después de fijar una pieza, el programa verifica si existen líneas completamente ocupadas.

Cuando una línea está completa:

1. La línea es eliminada.
2. Las filas superiores se desplazan hacia abajo.
3. Se actualiza la cantidad de líneas eliminadas.
4. Se actualiza la puntuación.
5. Se comprueba el nivel actual.
6. La velocidad de caída puede aumentar.

### Puntuación y niveles

La puntuación depende de la cantidad de líneas eliminadas y del nivel actual:

```java
puntuacion += lineasEliminadas * 100 * nivel;
```

Cada 10 líneas eliminadas aumenta el nivel.

Al aumentar el nivel, disminuye el intervalo del temporizador, haciendo que las piezas caigan más rápidamente.

### Game Over

El juego termina cuando una nueva pieza no puede aparecer en la parte superior del tablero porque las posiciones necesarias ya están ocupadas.

Después de Game Over, el jugador puede presionar `R` para reiniciar la partida.

## Principales métodos

| Método             | Función                                   |
| ------------------ | ----------------------------------------- |
| `nuevaPieza()`     | Genera y posiciona una nueva pieza        |
| `copiarPieza()`    | Crea una copia independiente de una pieza |
| `colisiona()`      | Verifica si existe una colisión           |
| `bajarPieza()`     | Controla el movimiento vertical           |
| `fijarPieza()`     | Fija la pieza dentro del tablero          |
| `eliminarLineas()` | Detecta y elimina líneas completas        |
| `moverIzquierda()` | Mueve la pieza hacia la izquierda         |
| `moverDerecha()`   | Mueve la pieza hacia la derecha           |
| `rotarPieza()`     | Gira la pieza 90 grados                   |
| `reiniciar()`      | Reinicia el estado de la partida          |
| `paintComponent()` | Dibuja el tablero y las piezas            |
| `dibujarCelda()`   | Dibuja una celda individual               |

## Conceptos de Programación I aplicados

- Variables y constantes
- Tipos de datos
- Estructuras condicionales
- Estructuras repetitivas
- Matrices bidimensionales
- Matrices tridimensionales
- Métodos
- Clases y objetos
- Programación orientada a objetos
- Números aleatorios
- Eventos de teclado
- Temporizadores
- Interfaz gráfica

## Cómo ejecutar

### Requisitos

- JDK 8 o superior
- Un IDE compatible con Java, como NetBeans, IntelliJ IDEA, Eclipse o Visual Studio Code

### Pasos

1. Clonar o descargar el repositorio.
2. Abrir el proyecto en el IDE.
3. Verificar que la clase principal sea `Tetris`.
4. Compilar el proyecto.
5. Ejecutar el método `main()`.
6. Utilizar las teclas indicadas en la sección de controles.

## Autor

**Bryan Maciel de Almeida**

**Materia:** Programación I

**Proyecto:** Tetris en Java

---

<p align="center">
  Proyecto académico desarrollado para la materia <strong>Programación I</strong>
</p>
