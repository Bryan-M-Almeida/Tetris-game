# Tetris

<p align="center">
  <strong>Juego clásico de Tetris desarrollado en Java</strong>
</p>

<p align="center">
  Proyecto académico para la materia <strong>Programación I</strong>
</p>

---

## Descripción

Tetris es un juego clásico desarrollado en **Java utilizando Java Swing**, en el que el jugador debe controlar diferentes piezas que caen desde la parte superior del tablero.

El objetivo es organizar las piezas para completar líneas horizontales. Cuando una línea se completa, desaparece y el jugador recibe puntos.

A medida que se eliminan líneas, el nivel aumenta y la velocidad de caída de las piezas se incrementa, haciendo que el juego sea progresivamente más difícil.

El proyecto fue desarrollado aplicando conceptos fundamentales de **Programación I y Programación Orientada a Objetos**, además de estructuras de datos mediante matrices, eventos de teclado, temporizadores y representación gráfica.

---

## Características

- Tablero de 20 filas × 10 columnas.
- 7 piezas clásicas del Tetris.
- Generación aleatoria de piezas.
- Vista previa de la próxima pieza.
- Movimiento hacia la izquierda y derecha.
- Rotación de piezas.
- Caída automática.
- Caída manual.
- Caída instantánea (_Hard Drop_).
- Detección de colisiones.
- Eliminación de líneas completas.
- Sistema de puntuación.
- Sistema de niveles.
- Aumento progresivo de la dificultad.
- Sistema de pausa.
- Detección de Game Over.
- Reinicio de la partida.
- Interfaz gráfica personalizada.
- Colores diferenciados para cada pieza.
- Diseño visual oscuro.
- Efectos visuales en las piezas.
- Arquitectura modular mediante diferentes clases.

---

## Controles

|  Tecla  | Acción                         |
| :-----: | :----------------------------- |
|   `←`   | Mover hacia la izquierda       |
|   `→`   | Mover hacia la derecha         |
|   `↓`   | Bajar la pieza                 |
|   `↑`   | Rotar la pieza                 |
| `SPACE` | Caída instantánea              |
|   `P`   | Pausar / continuar             |
|   `R`   | Reiniciar después de Game Over |

---

## Tecnologías utilizadas

- **Java**
- **Java Swing**
- **JFrame**
- **JPanel**
- **Graphics2D**
- **Timer**
- **KeyListener**
- **Enum**
- **Matrices bidimensionales**
- **Programación Orientada a Objetos**

---

# Arquitectura del proyecto

El proyecto fue dividido en diferentes clases para separar las responsabilidades del programa.

```text
Tetris/
│
├── Tetris.java
├── TetrisPanel.java
├── Juego.java
├── Tablero.java
├── Pieza.java
└── PiezaTipo.java
```

### Responsabilidad de cada clase

| Clase         | Responsabilidad                                       |
| :------------ | :---------------------------------------------------- |
| `Tetris`      | Punto de entrada de la aplicación                     |
| `TetrisPanel` | Interfaz gráfica, dibujo y entrada del teclado        |
| `Juego`       | Control de las reglas y estado de la partida          |
| `Tablero`     | Administración de la matriz y detección de colisiones |
| `Pieza`       | Movimiento, posición y rotación de las piezas         |
| `PiezaTipo`   | Definición de las piezas y sus colores                |

Esta separación permite que cada clase tenga una responsabilidad específica y facilita el mantenimiento y comprensión del código.

---

# Funcionamiento

## Tablero

El tablero está representado mediante una matriz bidimensional de 20 filas y 10 columnas.

```java
private final int[][] matriz;
```

Cada posición de la matriz representa una celda del tablero.

- `0` representa una celda vacía.
- Los valores del `1` al `7` representan diferentes tipos de piezas.

El tablero se encuentra encapsulado dentro de la clase `Tablero`.

---

## Piezas

El juego utiliza las siete piezas clásicas del Tetris:

- I
- J
- L
- O
- S
- T
- Z

Las piezas están definidas mediante el `enum PiezaTipo`.

Cada tipo contiene:

- La matriz que representa su forma.
- El color utilizado para representarla visualmente.

Ejemplo:

```java
I(
    new int[][]{
        {1, 1, 1, 1}
    },
    new Color(0, 220, 255)
)
```

Esto permite asociar directamente la forma y el color de cada pieza.

---

## Generación aleatoria

La siguiente pieza se selecciona utilizando la clase `Random`.

```java
Random random = new Random();
```

El programa selecciona aleatoriamente uno de los siete tipos disponibles.

Además, el juego mantiene una **próxima pieza**, que se muestra en la interfaz antes de que aparezca en el tablero.

---

## Movimiento

La pieza puede desplazarse horizontalmente mediante las teclas:

- `←` para mover hacia la izquierda.
- `→` para mover hacia la derecha.

Antes de realizar cada movimiento, el juego verifica si la nueva posición es válida.

Por ejemplo:

```java
if (!tablero.hayColision(
        piezaActual,
        piezaActual.getX() - 1,
        piezaActual.getY())) {

    piezaActual.moverIzquierda();
}
```

De esta forma, la pieza no puede atravesar los límites del tablero ni otras piezas.

---

## Rotación

Las piezas pueden rotarse 90 grados en sentido horario.

La rotación se realiza utilizando una nueva matriz con las dimensiones invertidas.

```java
int[][] rotada =
        new int[columnas][filas];
```

Posteriormente se calcula la nueva posición de cada elemento de la matriz.

La rotación solamente se aplica si la nueva posición no genera una colisión.

---

## Colisiones

La detección de colisiones es responsabilidad de la clase `Tablero`.

Se comprueban principalmente tres situaciones:

1. La pieza sale por los límites laterales.
2. La pieza alcanza el límite inferior.
3. La pieza intenta ocupar una posición que ya está ocupada.

Cuando la pieza ya no puede continuar descendiendo, se fija permanentemente dentro del tablero.

---

## Fijación de las piezas

Cuando una pieza llega a una posición en la que ya no puede descender, sus valores son copiados a la matriz permanente del tablero.

```java
tablero.fijarPieza(piezaActual);
```

Después de esto, la pieza deja de ser independiente y pasa a formar parte del tablero.

---

# Eliminación de líneas

Después de fijar una pieza, el programa verifica si alguna fila está completamente ocupada.

Una línea completa se elimina y las filas superiores se desplazan hacia abajo.

El proceso es:

1. Buscar una fila completa.
2. Eliminar la fila.
3. Desplazar las filas superiores.
4. Limpiar la primera fila.
5. Contabilizar la línea eliminada.
6. Actualizar la puntuación.
7. Actualizar el nivel.

El método utilizado es:

```java
eliminarLineas()
```

---

# Sistema de puntuación

La puntuación depende de la cantidad de líneas eliminadas simultáneamente y del nivel actual.

| Líneas eliminadas | Puntos base |
| :---------------: | :---------: |
|         1         |     100     |
|         2         |     300     |
|         3         |     500     |
|         4         |     800     |

Los puntos obtenidos son multiplicados por el nivel actual.

Por ejemplo:

```java
puntuacion += calcularPuntos(
        lineasEliminadas
);
```

Esto recompensa al jugador por eliminar varias líneas simultáneamente.

---

# Sistema de niveles

El nivel aumenta cada 10 líneas eliminadas.

```java
nivel = lineas / 10 + 1;
```

A medida que aumenta el nivel, disminuye el intervalo del temporizador.

La velocidad se calcula mediante:

```java
int velocidad = Math.max(
        100,
        500 - (nivel - 1) * 45
);
```

De esta manera, las piezas caen progresivamente más rápido.

---

# Caída instantánea

El jugador puede utilizar la tecla `SPACE` para realizar una caída instantánea.

El programa mueve la pieza hacia abajo hasta encontrar la posición más baja posible.

```java
while (!tablero.hayColision(
        piezaActual,
        piezaActual.getX(),
        piezaActual.getY() + 1)) {

    piezaActual.bajar();
}
```

Después de alcanzar la posición final, la pieza se fija inmediatamente en el tablero.

---

# Sistema de pausa

La tecla `P` permite pausar y continuar la partida.

```java
juego.cambiarPausa();
```

Cuando el juego está pausado:

- La pieza deja de caer.
- Los movimientos quedan bloqueados.
- La pantalla muestra un mensaje de pausa.

Al presionar nuevamente `P`, la partida continúa.

---

# Próxima pieza

El juego mantiene una pieza adicional que será utilizada después de la pieza actual.

La próxima pieza se muestra en el panel lateral.

Esto permite al jugador anticipar cuál será la siguiente pieza y tomar mejores decisiones.

---

# Interfaz gráfica

La interfaz fue desarrollada utilizando **Java Swing**.

La clase `TetrisPanel` es responsable de representar visualmente el juego.

Entre los elementos gráficos se encuentran:

- Tablero.
- Cuadrícula.
- Piezas.
- Puntuación.
- Nivel.
- Líneas eliminadas.
- Próxima pieza.
- Controles.
- Pantalla de pausa.
- Pantalla de Game Over.

Para mejorar la apariencia se utiliza `Graphics2D` y diferentes colores para cada pieza.

Las piezas también poseen bordes y pequeños efectos de iluminación para diferenciarlas visualmente.

---

# Game Over

El juego termina cuando una nueva pieza no puede aparecer en la parte superior del tablero.

La condición se verifica mediante:

```java
if (tablero.hayColision(
        piezaActual,
        piezaActual.getX(),
        piezaActual.getY())) {

    gameOver = true;
}
```

Cuando ocurre Game Over:

- La pieza deja de aparecer.
- El temporizador deja de actualizar el juego.
- Se muestra el mensaje `GAME OVER`.
- El jugador puede presionar `R` para iniciar una nueva partida.

---

# Temporizador

El movimiento automático de las piezas es controlado mediante `javax.swing.Timer`.

```java
timer = new Timer(500, this);
```

Cada vez que el temporizador se ejecuta, la pieza intenta descender una posición.

La velocidad se modifica automáticamente según el nivel del jugador.

---

# Principales métodos

### Clase `Juego`

| Método               | Función                       |
| :------------------- | :---------------------------- |
| `reiniciar()`        | Reinicia la partida           |
| `nuevaPieza()`       | Genera una nueva pieza        |
| `bajar()`            | Controla el descenso          |
| `moverIzquierda()`   | Mueve la pieza a la izquierda |
| `moverDerecha()`     | Mueve la pieza a la derecha   |
| `rotar()`            | Rota la pieza                 |
| `caidaInstantanea()` | Realiza un Hard Drop          |
| `cambiarPausa()`     | Pausa o continúa el juego     |

### Clase `Tablero`

| Método             | Función                          |
| :----------------- | :------------------------------- |
| `hayColision()`    | Detecta posibles colisiones      |
| `fijarPieza()`     | Guarda la pieza en el tablero    |
| `eliminarLineas()` | Busca y elimina líneas completas |
| `limpiar()`        | Limpia completamente el tablero  |

### Clase `Pieza`

| Método              | Función                           |
| :------------------ | :-------------------------------- |
| `moverIzquierda()`  | Mueve la pieza hacia la izquierda |
| `moverDerecha()`    | Mueve la pieza hacia la derecha   |
| `bajar()`           | Mueve la pieza hacia abajo        |
| `rotar()`           | Calcula la rotación               |
| `aplicarRotacion()` | Aplica la nueva rotación          |

### Clase `TetrisPanel`

| Método                  | Función                          |
| :---------------------- | :------------------------------- |
| `paintComponent()`      | Dibuja la interfaz               |
| `dibujarTablero()`      | Dibuja el tablero                |
| `dibujarPieza()`        | Dibuja la pieza actual           |
| `dibujarCelda()`        | Dibuja una celda individual      |
| `dibujarProximaPieza()` | Muestra la próxima pieza         |
| `dibujarPausa()`        | Muestra la pantalla de pausa     |
| `dibujarGameOver()`     | Muestra la pantalla de Game Over |

---

# Conceptos de Programación I aplicados

El proyecto utiliza diferentes conceptos estudiados durante la materia:

- Variables y constantes.
- Tipos de datos.
- Operadores.
- Estructuras condicionales.
- Estructuras repetitivas.
- Métodos.
- Parámetros y valores de retorno.
- Clases y objetos.
- Encapsulamiento.
- Programación Orientada a Objetos.
- Matrices bidimensionales.
- Enumeraciones (`enum`).
- Números aleatorios.
- Eventos de teclado.
- Temporizadores.
- Colisiones.
- Interfaz gráfica.
- Manejo de eventos.
- Separación de responsabilidades.

---

# Cómo ejecutar

## Requisitos

- JDK 8 o superior.
- NetBeans, IntelliJ IDEA, Eclipse, Visual Studio Code u otro IDE compatible con Java.

## Pasos

1. Clonar o descargar el repositorio.
2. Abrir el proyecto en el IDE.
3. Agregar todos los archivos `.java` al mismo proyecto.
4. Verificar que la clase principal sea `Tetris`.
5. Compilar el proyecto.
6. Ejecutar el método `main()`.
7. Utilizar las teclas indicadas en la sección de controles.

---

# Estructura de funcionamiento

El flujo principal del juego puede resumirse de la siguiente manera:

```text
Inicio
  ↓
Crear tablero
  ↓
Generar pieza
  ↓
Mostrar pieza
  ↓
¿Puede bajar?
  ├── Sí → Bajar pieza
  │          ↓
  │       Repetir
  │
  └── No → Fijar pieza
              ↓
        Eliminar líneas
              ↓
        Actualizar puntos
              ↓
        Actualizar nivel
              ↓
        Generar nueva pieza
              ↓
       ¿Puede aparecer?
          ├── Sí → Continuar
          └── No → GAME OVER
```

---

# Autor

**Bryan Maciel de Almeida**

**Materia:** Programación I

**Proyecto:** Tetris en Java

---

<p align="center">
  Proyecto académico desarrollado para la materia <strong>Programación I</strong>
</p>
