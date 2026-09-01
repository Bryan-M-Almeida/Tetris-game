public class Tablero {

    public static final int FILAS = 20;
    public static final int COLUMNAS = 10;

    private final int[][] matriz;

    public Tablero() {
        matriz = new int[FILAS][COLUMNAS];
    }

    public int getCelda(int fila, int columna) {
        return matriz[fila][columna];
    }

    public boolean hayColision(Pieza pieza, int nuevoX, int nuevoY) {

        int[][] forma = pieza.getForma();

        for (int fila = 0; fila < forma.length; fila++) {

            for (int columna = 0; columna < forma[fila].length; columna++) {

                if (forma[fila][columna] == 0) {
                    continue;
                }

                int x = nuevoX + columna;
                int y = nuevoY + fila;

                if (x < 0 || x >= COLUMNAS) {
                    return true;
                }

                if (y >= FILAS) {
                    return true;
                }

                if (y >= 0 && matriz[y][x] != 0) {
                    return true;
                }
            }
        }

        return false;
    }

    public void fijarPieza(Pieza pieza) {

        int[][] forma = pieza.getForma();

        for (int fila = 0; fila < forma.length; fila++) {

            for (int columna = 0; columna < forma[fila].length; columna++) {

                if (forma[fila][columna] != 0) {

                    int x = pieza.getX() + columna;
                    int y = pieza.getY() + fila;

                    if (y >= 0 &&
                            y < FILAS &&
                            x >= 0 &&
                            x < COLUMNAS) {

                        matriz[y][x] = forma[fila][columna];
                    }
                }
            }
        }
    }

    public int eliminarLineas() {

        int eliminadas = 0;

        for (int fila = FILAS - 1; fila >= 0; fila--) {

            boolean completa = true;

            for (int columna = 0; columna < COLUMNAS; columna++) {

                if (matriz[fila][columna] == 0) {
                    completa = false;
                    break;
                }
            }

            if (completa) {

                eliminarFila(fila);

                eliminadas++;

                fila++;
            }
        }

        return eliminadas;
    }

    private void eliminarFila(int fila) {

        for (int f = fila; f > 0; f--) {

            for (int c = 0; c < COLUMNAS; c++) {

                matriz[f][c] = matriz[f - 1][c];
            }
        }

        for (int c = 0; c < COLUMNAS; c++) {
            matriz[0][c] = 0;
        }
    }

    public void limpiar() {

        for (int fila = 0; fila < FILAS; fila++) {

            for (int columna = 0; columna < COLUMNAS; columna++) {

                matriz[fila][columna] = 0;
            }
        }
    }
}