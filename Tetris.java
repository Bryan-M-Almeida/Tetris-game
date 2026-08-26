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

public class Tetris extends JPanel {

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

    }

    public static void main(String[] args) {
    }
}
