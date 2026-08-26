import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

/**
 * ============================================================
 * PROYECTO: TETRIS
 * ============================================================
 *
 * Juego de Tetris desarrollado utilizando Java Swing.
 *
 * Conceptos principales utilizados:
 * - Programación orientada a objetos
 * - Matrices bidimensionales y tridimensionales
 * - Estructuras de repetición
 * - Estructuras condicionales
 * - Métodos
 * - Eventos de teclado
 * - Temporizadores
 * - Generación de números aleatorios
 * - Colisiones
 * - Representación gráfica mediante Swing
 *
 * @author Bryan
 */
public class Tetris extends JPanel implements ActionListener, KeyListener {

    // ========================================================
    // CONFIGURACIÓN DEL TABLERO
    // ========================================================

    /**
     * Número de filas del tablero.
     */
    private static final int FILAS = 20;

    /**
     * Número de columnas del tablero.
     */
    private static final int COLUMNAS = 10;

    /**
     * Tamaño de cada celda del tablero en píxeles.
     */
    private static final int TAM_CELDA = 30;

    // ========================================================
    // ESTADO DEL TABLERO
    // ========================================================

    /**
     * Matriz que representa el tablero del juego.
     *
     * Valor 0:
     * Celda vacía.
     *
     * Valores 1-7:
     * Representan los diferentes tipos de piezas.
     */
    private int[][] tablero = new int[FILAS][COLUMNAS];

    // ========================================================
    // ESTADO DE LA PIEZA ACTUAL
    // ========================================================

    /**
     * Matriz que representa la pieza que está cayendo.
     */
    private int[][] pieza;

    /**
     * Posición horizontal de la pieza dentro del tablero.
     */
    private int piezaX;

    /**
     * Posición vertical de la pieza dentro del tablero.
     */
    private int piezaY;

    // ========================================================
    // SISTEMA DE PUNTUACIÓN
    // ========================================================

    /**
     * Puntuación acumulada por el jugador.
     */
    private int puntuacion = 0;

    /**
     * Cantidad total de líneas eliminadas.
     */
    private int lineas = 0;

    /**
     * Nivel actual del jugador.
     */
    private int nivel = 1;

    // ========================================================
    // CONTROL DEL JUEGO
    // ========================================================

    /**
     * Temporizador responsable de controlar
     * la caída automática de las piezas.
     */
    private Timer timer;

    /**
     * Generador de números aleatorios utilizado
     * para seleccionar las piezas.
     */
    private Random random = new Random();

    /**
     * Indica si el juego terminó.
     */
    private boolean gameOver = false;

    // ========================================================
    // COLORES DE LAS PIEZAS
    // ========================================================

    /**
     * Arreglo de colores utilizados para representar
     * visualmente cada tipo de pieza.
     *
     * El índice del arreglo corresponde al valor
     * almacenado en la matriz del tablero.
     */
    private Color[] colores = {
            Color.BLACK, // 0 - Celda vacía
            Color.CYAN, // 1 - Pieza I
            Color.BLUE, // 2 - Pieza J
            Color.ORANGE, // 3 - Pieza L
            Color.YELLOW, // 4 - Pieza O
            Color.GREEN, // 5 - Pieza S
            Color.MAGENTA, // 6 - Pieza T
            Color.RED // 7 - Pieza Z
    };

    // ========================================================
    // DEFINICIÓN DE LAS PIEZAS DEL TETRIS
    // ========================================================

    /**
     * Arreglo tridimensional que contiene las siete
     * piezas clásicas del Tetris.
     *
     * Cada pieza se representa mediante una matriz.
     *
     * El valor 0 representa una posición vacía.
     * Los valores del 1 al 7 identifican cada pieza.
     */
    private int[][][] piezas = {

            // ----------------------------------------------------
            // PIEZA I
            // ----------------------------------------------------
            {
                    { 1, 1, 1, 1 }
            },

            // ----------------------------------------------------
            // PIEZA J
            // ----------------------------------------------------
            {
                    { 2, 0, 0 },
                    { 2, 2, 2 }
            },

            // ----------------------------------------------------
            // PIEZA L
            // ----------------------------------------------------
            {
                    { 0, 0, 3 },
                    { 3, 3, 3 }
            },

            // ----------------------------------------------------
            // PIEZA O
            // ----------------------------------------------------
            {
                    { 4, 4 },
                    { 4, 4 }
            },

            // ----------------------------------------------------
            // PIEZA S
            // ----------------------------------------------------
            {
                    { 0, 5, 5 },
                    { 5, 5, 0 }
            },

            // ----------------------------------------------------
            // PIEZA T
            // ----------------------------------------------------
            {
                    { 0, 6, 0 },
                    { 6, 6, 6 }
            },

            // ----------------------------------------------------
            // PIEZA Z
            // ----------------------------------------------------
            {
                    { 7, 7, 0 },
                    { 0, 7, 7 }
            }
    };

    // ========================================================
    // CONSTRUCTOR
    // ========================================================

    /**
     * Inicializa el panel del juego.
     *
     * Configura:
     * - Dimensiones del tablero.
     * - Fondo.
     * - Control del teclado.
     * - Primera pieza.
     * - Temporizador de caída automática.
     */
    public Tetris() {

        // Define el tamaño total del área de juego.
        setPreferredSize(
                new Dimension(
                        COLUMNAS * TAM_CELDA,
                        FILAS * TAM_CELDA));

        // Define el color de fondo.
        setBackground(Color.BLACK);

        // Habilita la captura de eventos del teclado.
        addKeyListener(this);
        setFocusable(true);

        // Genera la primera pieza.
        nuevaPieza();

        // Configura el temporizador.
        // La pieza baja cada 500 milisegundos.
        timer = new Timer(500, this);
        timer.start();
    }

    // ========================================================
    // GENERACIÓN DE UNA NUEVA PIEZA
    // ========================================================

    /**
     * Selecciona aleatoriamente una nueva pieza
     * y la coloca en la parte superior del tablero.
     */
    private void nuevaPieza() {

        // Selecciona un índice aleatorio entre las piezas disponibles.
        int indice = random.nextInt(piezas.length);

        // Crea una copia independiente de la pieza seleccionada.
        pieza = copiarPieza(piezas[indice]);

        // Calcula la posición inicial horizontal.
        // La pieza aparece aproximadamente en el centro.
        piezaX = COLUMNAS / 2 - pieza[0].length / 2;

        // La pieza comienza en la parte superior.
        piezaY = 0;

        // Verifica si la nueva pieza puede aparecer.
        // Si no puede, significa que el tablero está lleno.
        if (colisiona(pieza, piezaX, piezaY)) {

            gameOver = true;

            // Detiene la caída automática.
            timer.stop();
        }
    }

    // ========================================================
    // COPIA DE UNA PIEZA
    // ========================================================

    /**
     * Crea una copia independiente de una matriz de pieza.
     *
     * Esto evita modificar directamente la pieza almacenada
     * en el arreglo general de piezas.
     *
     * @param original matriz original de la pieza
     * @return copia independiente de la pieza
     */
    private int[][] copiarPieza(int[][] original) {

        int[][] copia = new int[original.length][original[0].length];

        // Recorre todas las filas de la matriz.
        for (int i = 0; i < original.length; i++) {

            // Recorre todas las columnas de la matriz.
            for (int j = 0; j < original[i].length; j++) {

                copia[i][j] = original[i][j];
            }
        }

        return copia;
    }

    // ========================================================
    // DETECCIÓN DE COLISIONES
    // ========================================================

    /**
     * Verifica si una pieza puede ocupar una determinada posición.
     *
     * Se considera una colisión cuando:
     *
     * 1. La pieza sale por los límites laterales.
     * 2. La pieza supera el límite inferior.
     * 3. La pieza intenta ocupar una celda ya utilizada.
     *
     * @param p matriz que representa la pieza
     * @param x posición horizontal
     * @param y posición vertical
     * @return true si existe una colisión
     */
    private boolean colisiona(int[][] p, int x, int y) {

        // Recorre las filas de la pieza.
        for (int fila = 0; fila < p.length; fila++) {

            // Recorre las columnas de la pieza.
            for (int columna = 0; columna < p[fila].length; columna++) {

                // Solo se analizan las celdas ocupadas.
                if (p[fila][columna] != 0) {

                    // Calcula la posición real dentro del tablero.
                    int nuevaX = x + columna;
                    int nuevaY = y + fila;

                    // Verifica los límites horizontales.
                    if (nuevaX < 0 || nuevaX >= COLUMNAS) {
                        return true;
                    }

                    // Verifica el límite inferior.
                    if (nuevaY >= FILAS) {
                        return true;
                    }

                    // Verifica si existe otra pieza en esa posición.
                    if (nuevaY >= 0 &&
                            tablero[nuevaY][nuevaX] != 0) {

                        return true;
                    }
                }
            }
        }

        // Si ninguna condición anterior se cumple,
        // la posición es válida.
        return false;
    }

    // ========================================================
    // MOVIMIENTO VERTICAL DE LA PIEZA
    // ========================================================

    /**
     * Intenta mover la pieza una posición hacia abajo.
     *
     * Si existe una colisión, la pieza se fija en el tablero,
     * se eliminan las líneas completas y se genera una nueva pieza.
     */
    private void bajarPieza() {

        // Comprueba si la pieza puede bajar una posición.
        if (!colisiona(pieza, piezaX, piezaY + 1)) {

            // Si puede bajar, aumenta su posición vertical.
            piezaY++;

        } else {

            // La pieza no puede continuar bajando.
            // Se convierte en parte permanente del tablero.
            fijarPieza();

            // Comprueba si se completaron líneas.
            eliminarLineas();

            // Genera la siguiente pieza.
            nuevaPieza();
        }

        // Solicita una nueva representación gráfica.
        repaint();
    }

    // ========================================================
    // FIJACIÓN DE LA PIEZA EN EL TABLERO
    // ========================================================

    /**
     * Copia las celdas ocupadas de la pieza actual
     * dentro de la matriz permanente del tablero.
     */
    public static void main(String[] args) {
    }
}
