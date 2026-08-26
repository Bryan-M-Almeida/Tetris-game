```html
<h1 align="center">Tetris</h1>

<p align="center">
  <strong>Juego clásico de Tetris desarrollado en Java</strong>
</p>

<hr />

<h2>Descripción</h2>

<p>
  Tetris es un juego clásico en el que el jugador debe controlar diferentes
  piezas que caen desde la parte superior del tablero. El objetivo es organizar
  las piezas para completar líneas horizontales.
</p>

<p>
  Cuando una línea se completa, esta desaparece y el jugador recibe puntos. A
  medida que se eliminan más líneas, el nivel aumenta y las piezas comienzan a
  caer más rápidamente.
</p>

<h2>Características</h2>

<ul>
  <li>Tablero de 20 filas y 10 columnas.</li>
  <li>Las siete piezas clásicas del Tetris.</li>
  <li>Generación aleatoria de piezas.</li>
  <li>Movimiento hacia la izquierda y derecha.</li>
  <li>Rotación de las piezas.</li>
  <li>Caída automática.</li>
  <li>Caída instantánea.</li>
  <li>Detección de colisiones.</li>
  <li>Eliminación de líneas completas.</li>
  <li>Sistema de puntuación.</li>
  <li>Sistema de niveles.</li>
  <li>Aumento progresivo de la dificultad.</li>
  <li>Sistema de Game Over.</li>
  <li>Reinicio de la partida.</li>
</ul>

<h2>Controles</h2>

<table>
  <tr>
    <th>Tecla</th>
    <th>Acción</th>
  </tr>
  <tr>
    <td>←</td>
    <td>Mover hacia la izquierda</td>
  </tr>
  <tr>
    <td>→</td>
    <td>Mover hacia la derecha</td>
  </tr>
  <tr>
    <td>↓</td>
    <td>Acelerar la caída</td>
  </tr>
  <tr>
    <td>↑</td>
    <td>Rotar la pieza</td>
  </tr>
  <tr>
    <td>SPACE</td>
    <td>Caída instantánea</td>
  </tr>
  <tr>
    <td>R</td>
    <td>Reiniciar después de Game Over</td>
  </tr>
</table>

<h2>Tecnologías</h2>

<ul>
  <li>Java</li>
  <li>Java Swing</li>
  <li>JFrame</li>
  <li>JPanel</li>
  <li>Graphics</li>
  <li>Timer</li>
  <li>KeyListener</li>
</ul>

<h2>Funcionamiento</h2>

<h3>Tablero</h3>

<p>
  El tablero está representado mediante una matriz de
  <code>20 × 10</code>. Cada posición de la matriz representa una celda del
  juego.
</p>

<p>
  El valor <code>0</code> representa una celda vacía, mientras que los valores
  del <code>1</code> al <code>7</code> representan los diferentes tipos de
  piezas.
</p>

<h3>Piezas</h3>

<p>El juego utiliza las siete piezas clásicas:</p>

<ul>
  <li>I</li>
  <li>J</li>
  <li>L</li>
  <li>O</li>
  <li>S</li>
  <li>T</li>
  <li>Z</li>
</ul>

<h3>Colisiones</h3>

<p>
  El juego comprueba constantemente si la pieza puede ocupar una determinada
  posición. Se detectan colisiones con los límites del tablero y con las piezas
  que ya se encuentran colocadas.
</p>

<h3>Eliminación de líneas</h3>

<p>
  Cuando una fila queda completamente ocupada, se elimina y las filas superiores
  se desplazan hacia abajo.
</p>

<h3>Puntuación y niveles</h3>

<p>
  La puntuación aumenta cada vez que el jugador elimina una o más líneas. Cada
  diez líneas eliminadas se incrementa el nivel.
</p>

<p>
  Al aumentar el nivel, disminuye el intervalo de caída de las piezas, haciendo
  que el juego sea progresivamente más rápido.
</p>

<h2>Conceptos aplicados</h2>

<ul>
  <li>Variables y constantes</li>
  <li>Estructuras condicionales</li>
  <li>Estructuras de repetición</li>
  <li>Matrices bidimensionales</li>
  <li>Matrices tridimensionales</li>
  <li>Métodos</li>
  <li>Clases y objetos</li>
  <li>Programación orientada a objetos</li>
  <li>Números aleatorios</li>
  <li>Eventos de teclado</li>
  <li>Temporizadores</li>
  <li>Interfaz gráfica</li>
</ul>

<h2>Cómo ejecutar</h2>

<ol>
  <li>Abrir el proyecto en un entorno de desarrollo compatible con Java.</li>
  <li>Verificar que el archivo principal sea <code>Tetris.java</code>.</li>
  <li>Compilar el proyecto.</li>
  <li>Ejecutar la clase <code>Tetris</code>.</li>
  <li>Utilizar las teclas indicadas en la sección de controles.</li>
</ol>

<h2>Autor</h2>

<p>
  <strong>Bryan Maciel de Almeida</strong>
</p>

<p><strong>Materia:</strong> Programación I</p>

<hr />

<p align="center">Proyecto académico — Programación I</p>
```
