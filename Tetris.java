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

    private void fijarPieza() {

        // Recorre las filas de la pieza.
        for (int fila = 0; fila < pieza.length; fila++) {

            // Recorre las columnas de la pieza.
            for (int columna = 0; columna < pieza[fila].length; columna++) {

                // Ignora las posiciones vacías.
                if (pieza[fila][columna] != 0) {

                    // Calcula la posición correspondiente
                    // dentro del tablero.
                    int y = piezaY + fila;
                    int x = piezaX + columna;

                    // Verifica que la posición sea válida.
                    if (y >= 0 && y < FILAS &&
                            x >= 0 && x < COLUMNAS) {

                        // Guarda el tipo de pieza en el tablero.
                        tablero[y][x] = pieza[fila][columna];
                    }
                }
            }
        }
    }

    // ========================================================
    // ELIMINACIÓN DE LÍNEAS COMPLETAS
    // ========================================================

    /**
     * Busca líneas completamente ocupadas y las elimina.
     *
     * Después de eliminar una línea, todas las líneas superiores
     * se desplazan una posición hacia abajo.
     *
     * También actualiza:
     * - Puntuación.
     * - Número de líneas.
     * - Nivel.
     * - Velocidad del juego.
     */
    private void eliminarLineas() {

        int lineasEliminadas = 0;

        // Comienza desde la última fila porque las líneas
        // completas normalmente se encuentran en la parte inferior.
        for (int fila = FILAS - 1; fila >= 0; fila--) {

            boolean completa = true;

            // Comprueba todas las columnas de la fila.
            for (int columna = 0; columna < COLUMNAS; columna++) {

                // Si existe una celda vacía,
                // la línea no está completa.
                if (tablero[fila][columna] == 0) {

                    completa = false;
                    break;
                }
            }

            // Si todas las celdas están ocupadas,
            // elimina la línea.
            if (completa) {

                lineasEliminadas++;

                // Desplaza todas las filas superiores
                // una posición hacia abajo.
                for (int f = fila; f > 0; f--) {

                    for (int c = 0; c < COLUMNAS; c++) {

                        tablero[f][c] = tablero[f - 1][c];
                    }
                }

                // Limpia la primera fila del tablero.
                for (int c = 0; c < COLUMNAS; c++) {
                    tablero[0][c] = 0;
                }

                // Vuelve a comprobar la misma fila porque
                // una nueva línea puede haber ocupado su posición.
                fila++;
            }
        }

        // Si se eliminó al menos una línea,
        // actualiza el sistema de puntuación.
        if (lineasEliminadas > 0) {

            // Acumula el número total de líneas eliminadas.
            lineas += lineasEliminadas;

            // Calcula la puntuación según el nivel actual.
            puntuacion += lineasEliminadas * 100 * nivel;

            // Cada 10 líneas aumenta el nivel.
            nivel = lineas / 10 + 1;

            // Reduce el intervalo del temporizador
            // para aumentar progresivamente la dificultad.
            int velocidad = Math.max(
                    100,
                    500 - (nivel - 1) * 50);

            timer.setDelay(velocidad);
        }
    }

    // ========================================================
    // MOVIMIENTO HORIZONTAL
    // ========================================================

    /**
     * Intenta mover la pieza una posición hacia la izquierda.
     */
    private void moverIzquierda() {

        // Solo permite el movimiento si no existe colisión.
        if (!colisiona(pieza, piezaX - 1, piezaY)) {
            piezaX--;
        }

        repaint();
    }

    /**
     * Intenta mover la pieza una posición hacia la derecha.
     */
    private void moverDerecha() {

        // Solo permite el movimiento si no existe colisión.
        if (!colisiona(pieza, piezaX + 1, piezaY)) {
            piezaX++;
        }

        repaint();
    }

    // ========================================================
    // ROTACIÓN DE LA PIEZA
    // ========================================================

    /**
     * Gira la matriz de la pieza 90 grados en sentido horario.
     *
     * La rotación se realiza utilizando una nueva matriz
     * con las dimensiones invertidas.
     */
    private void rotarPieza() {

        // Dimensiones originales de la pieza.
        int filas = pieza.length;
        int columnas = pieza[0].length;

        // En una rotación de 90 grados,
        // las filas se convierten en columnas.
        int[][] rotada = new int[columnas][filas];

        // Recorre la matriz original.
        for (int fila = 0; fila < filas; fila++) {

            for (int columna = 0; columna < columnas; columna++) {

                // Fórmula para rotación de una matriz 90°.
                rotada[columna][filas - 1 - fila] = pieza[fila][columna];
            }
        }

        // La rotación solo se aplica si la nueva posición
        // no genera una colisión.
        if (!colisiona(rotada, piezaX, piezaY)) {
            pieza = rotada;
        }

        repaint();
    }

    // ========================================================
    // REINICIO DEL JUEGO
    // ========================================================

    /**
     * Restablece todos los valores del juego
     * y comienza una nueva partida.
     */
    private void reiniciar() {

        // Crea un tablero completamente vacío.
        tablero = new int[FILAS][COLUMNAS];

        // Restablece la puntuación.
        puntuacion = 0;

        // Restablece las líneas eliminadas.
        lineas = 0;

        // Restablece el nivel.
        nivel = 1;

        // Desactiva el estado de Game Over.
        gameOver = false;

        // Restablece la velocidad inicial.
        timer.setDelay(500);

        // Inicia nuevamente el temporizador.
        timer.start();

        // Genera una nueva pieza.
        nuevaPieza();

        repaint();
    }

    // ========================================================
    // REPRESENTACIÓN GRÁFICA
    // ========================================================

    /**
     * Método responsable de dibujar todos los elementos
     * visuales del juego.
     *
     * Este método es llamado automáticamente por Swing
     * cuando el componente necesita ser actualizado.
     */
    @Override
    protected void paintComponent(Graphics g) {

        // Limpia el área antes de dibujar nuevamente.
        super.paintComponent(g);

        // ----------------------------------------------------
        // DIBUJO DEL TABLERO
        // ----------------------------------------------------

        for (int fila = 0; fila < FILAS; fila++) {

            for (int columna = 0; columna < COLUMNAS; columna++) {

                int valor = tablero[fila][columna];

                // Si la celda está ocupada,
                // dibuja la pieza correspondiente.
                if (valor != 0) {

                    dibujarCelda(
                            g,
                            columna,
                            fila,
                            colores[valor]);

                } else {

                    // Dibuja la cuadrícula para mostrar
                    // visualmente las posiciones disponibles.
                    g.setColor(Color.DARK_GRAY);

                    g.drawRect(
                            columna * TAM_CELDA,
                            fila * TAM_CELDA,
                            TAM_CELDA,
                            TAM_CELDA);
                }
            }
        }

        // ----------------------------------------------------
        // DIBUJO DE LA PIEZA ACTUAL
        // ----------------------------------------------------

        if (!gameOver) {

            for (int fila = 0; fila < pieza.length; fila++) {

                for (int columna = 0; columna < pieza[fila].length; columna++) {

                    if (pieza[fila][columna] != 0) {

                        dibujarCelda(
                                g,
                                piezaX + columna,
                                piezaY + fila,
                                colores[pieza[fila][columna]]);
                    }
                }
            }
        }

        // ----------------------------------------------------
        // MENSAJE DE GAME OVER
        // ----------------------------------------------------

        if (gameOver) {

            g.setColor(Color.WHITE);

            g.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            28));

            g.drawString(
                    "GAME OVER",
                    65,
                    260);

            g.setFont(
                    new Font(
                            "Arial",
                            Font.PLAIN,
                            16));

            g.drawString(
                    "Presiona R para reiniciar",
                    55,
                    290);
        }

        // ----------------------------------------------------
        // INFORMACIÓN DE LA PARTIDA
        // ----------------------------------------------------

        g.setColor(Color.WHITE);

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14));

        g.drawString(
                "Puntos: " + puntuacion,
                5,
                15);

        g.drawString(
                "Nivel: " + nivel,
                220,
                15);
    }

    // ========================================================
    // DIBUJO DE UNA CELDA
    // ========================================================

    /**
     * Dibuja una celda individual del tablero.
     *
     * @param g       objeto utilizado para realizar el dibujo
     * @param columna posición horizontal
     * @param fila    posición vertical
     * @param color   color de la celda
     */
    private void dibujarCelda(
            Graphics g,
            int columna,
            int fila,
            Color color) {

        // Convierte la posición de la matriz
        // en coordenadas de pantalla.
        int x = columna * TAM_CELDA;
        int y = fila * TAM_CELDA;

        // Define el color de relleno.
        g.setColor(color);

        // Dibuja el cuadrado.
        g.fillRect(
                x,
                y,
                TAM_CELDA,
                TAM_CELDA);

        // Dibuja el borde para separar las celdas.
        g.setColor(Color.BLACK);

        g.drawRect(
                x,
                y,
                TAM_CELDA,
                TAM_CELDA);
    }

    // ========================================================
    // EVENTO DEL TEMPORIZADOR
    // ========================================================

    /**
     * Método ejecutado automáticamente por el Timer.
     *
     * Su función es hacer que la pieza descienda
     * de forma automática.
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        if (!gameOver) {
            bajarPieza();
        }
    }

    // ========================================================
    // CONTROL DEL TECLADO
    // ========================================================

    /**
     * Procesa las teclas presionadas por el jugador.
     *
     * Controles:
     *
     * Flecha izquierda -> mover izquierda
     * Flecha derecha -> mover derecha
     * Flecha abajo -> acelerar caída
     * Flecha arriba -> rotar pieza
     * Espacio -> caída instantánea
     * R -> reiniciar después de Game Over
     */
    @Override
    public void keyPressed(KeyEvent e) {

        // Si el juego terminó, solamente permite
        // utilizar la tecla R para reiniciar.
        if (gameOver) {

            if (e.getKeyCode() == KeyEvent.VK_R) {
                reiniciar();
            }

            return;
        }

        // Determina qué acción realizar
        // según la tecla presionada.
        switch (e.getKeyCode()) {

            // Movimiento hacia la izquierda.
            case KeyEvent.VK_LEFT:
                moverIzquierda();
                break;

            // Movimiento hacia la derecha.
            case KeyEvent.VK_RIGHT:
                moverDerecha();
                break;

            // Descenso manual de una posición.
            case KeyEvent.VK_DOWN:
                bajarPieza();
                break;

            // Rotación de la pieza.
            case KeyEvent.VK_UP:
                rotarPieza();
                break;

            // Caída instantánea.
            case KeyEvent.VK_SPACE:

                // Continúa bajando mientras no exista
                // una colisión en la siguiente posición.
                while (!colisiona(
                        pieza,
                        piezaX,
                        piezaY + 1)) {

                    piezaY++;
                }

                // Fija la pieza después de llegar
                // a la posición más baja posible.
                bajarPieza();

                break;
        }
    }

    // ========================================================
    // MÉTODOS REQUERIDOS POR KEYLISTENER
    // ========================================================

    /**
     * Se ejecuta cuando se libera una tecla.
     *
     * No se necesita ninguna acción específica en este juego.
     */
    @Override
    public void keyReleased(KeyEvent e) {
    }

    /**
     * Se ejecuta cuando se escribe un carácter.
     *
     * No se necesita ninguna acción específica en este juego.
     */
    @Override
    public void keyTyped(KeyEvent e) {
    }

    // ========================================================
    // MÉTODO PRINCIPAL
    // ========================================================

    /**
     * Punto de entrada de la aplicación.
     *
     * Crea la ventana principal y agrega el panel
     * donde se ejecutará el juego.
     */

    public static void main(String[] args) {

        // Crea la ventana principal.
        JFrame ventana = new JFrame("Tetris");

        // Crea una instancia del juego.
        Tetris juego = new Tetris();

        // Agrega el panel del juego a la ventana.
        ventana.add(juego);

        // Ajusta automáticamente el tamaño de la ventana
        // según las dimensiones del panel.
        ventana.pack();

        // Define la operación al cerrar la ventana.
        ventana.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        // Centra la ventana en la pantalla.
        ventana.setLocationRelativeTo(null);

        // Impide modificar manualmente el tamaño.
        ventana.setResizable(false);

        // Hace visible la ventana.
        ventana.setVisible(true);

        // Solicita el foco para recibir eventos del teclado.
        juego.requestFocusInWindow();
    }

}
