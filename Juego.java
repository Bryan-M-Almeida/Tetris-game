import java.util.Random;

public class Juego {

    private final Tablero tablero;

    private Pieza piezaActual;
    private PiezaTipo proximaPieza;

    private final Random random;

    private int puntuacion;
    private int lineas;
    private int nivel;

    private boolean gameOver;
    private boolean pausado;

    public Juego() {

        tablero = new Tablero();
        random = new Random();

        reiniciar();
    }

    public void reiniciar() {

        tablero.limpiar();

        puntuacion = 0;
        lineas = 0;
        nivel = 1;

        gameOver = false;
        pausado = false;

        proximaPieza = piezaAleatoria();

        nuevaPieza();
    }

    private PiezaTipo piezaAleatoria() {

        PiezaTipo[] tipos = PiezaTipo.values();

        return tipos[random.nextInt(tipos.length)];
    }

    private void nuevaPieza() {

        piezaActual = new Pieza(proximaPieza);

        piezaActual.setX(
                Tablero.COLUMNAS / 2
                        - piezaActual.getForma()[0].length / 2);

        piezaActual.setY(0);

        proximaPieza = piezaAleatoria();

        if (tablero.hayColision(
                piezaActual,
                piezaActual.getX(),
                piezaActual.getY())) {

            gameOver = true;
        }
    }

    public void bajar() {

        if (gameOver || pausado) {
            return;
        }

        if (!tablero.hayColision(
                piezaActual,
                piezaActual.getX(),
                piezaActual.getY() + 1)) {

            piezaActual.bajar();

        } else {

            fijarPieza();
        }
    }

    private void fijarPieza() {

        tablero.fijarPieza(piezaActual);

        int lineasEliminadas = tablero.eliminarLineas();

        if (lineasEliminadas > 0) {

            lineas += lineasEliminadas;

            puntuacion += calcularPuntos(
                    lineasEliminadas);

            nivel = lineas / 10 + 1;
        }

        nuevaPieza();
    }

    private int calcularPuntos(int cantidad) {

        switch (cantidad) {

            case 1:
                return 100 * nivel;

            case 2:
                return 300 * nivel;

            case 3:
                return 500 * nivel;

            case 4:
                return 800 * nivel;

            default:
                return 0;
        }
    }

    public void moverIzquierda() {

        if (gameOver || pausado) {
            return;
        }

        if (!tablero.hayColision(
                piezaActual,
                piezaActual.getX() - 1,
                piezaActual.getY())) {

            piezaActual.moverEsquerda();
        }
    }

    public void moverDerecha() {

        if (gameOver || pausado) {
            return;
        }

        if (!tablero.hayColision(
                piezaActual,
                piezaActual.getX() + 1,
                piezaActual.getY())) {

            piezaActual.moverDireita();
        }
    }

    public void rotar() {

        if (gameOver || pausado) {
            return;
        }

        int[][] rotada = piezaActual.rotar();

        if (!tablero.hayColision(
                crearPiezaTemporal(rotada),
                piezaActual.getX(),
                piezaActual.getY())) {

            piezaActual.aplicarRotacion(rotada);
        }
    }

    private Pieza crearPiezaTemporal(int[][] forma) {

        Pieza temporal = new Pieza(piezaActual.getTipo());

        temporal.setX(piezaActual.getX());
        temporal.setY(piezaActual.getY());
        temporal.aplicarRotacion(forma);

        return temporal;
    }

    public void caidaInstantanea() {

        if (gameOver || pausado) {
            return;
        }

        while (!tablero.hayColision(
                piezaActual,
                piezaActual.getX(),
                piezaActual.getY() + 1)) {

            piezaActual.bajar();

            puntuacion += 2;
        }

        fijarPieza();
    }

    public void cambiarPausa() {

        if (!gameOver) {
            pausado = !pausado;
        }
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Pieza getPiezaActual() {
        return piezaActual;
    }

    public PiezaTipo getProximaPieza() {
        return proximaPieza;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public int getLineas() {
        return lineas;
    }

    public int getNivel() {
        return nivel;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isPausado() {
        return pausado;
    }
}