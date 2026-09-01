public class Pieza {

    private int[][] forma;
    private int x;
    private int y;

    private final PiezaTipo tipo;

    public Pieza(PiezaTipo tipo) {

        this.tipo = tipo;
        this.forma = copiarMatriz(tipo.getForma());

        x = 3;
        y = 0;
    }

    public void moverEsquerda() {
        x--;
    }

    public void moverDireita() {
        x++;
    }

    public void bajar() {
        y++;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int[][] getForma() {
        return forma;
    }

    public PiezaTipo getTipo() {
        return tipo;
    }

    public int[][] rotar() {

        int filas = forma.length;
        int columnas = forma[0].length;

        int[][] rotada = new int[columnas][filas];

        for (int fila = 0; fila < filas; fila++) {

            for (int columna = 0; columna < columnas; columna++) {

                rotada[columna][filas - 1 - fila] = forma[fila][columna];
            }
        }

        return rotada;
    }

    public void aplicarRotacion(int[][] nuevaForma) {
        forma = nuevaForma;
    }

    private int[][] copiarMatriz(int[][] original) {

        int[][] copia = new int[original.length][];

        for (int i = 0; i < original.length; i++) {
            copia[i] = original[i].clone();
        }

        return copia;
    }
}