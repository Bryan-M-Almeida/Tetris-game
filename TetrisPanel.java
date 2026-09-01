import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TetrisPanel extends JPanel implements ActionListener, KeyListener {

    private static final int TAM_CELDA = 30;

    private final Juego juego;
    private final Timer timer;

    private final Color fondo = new Color(15, 18, 30);
    private final Color fondoTablero = new Color(20, 24, 40);
    private final Color grid = new Color(45, 50, 70);

    public TetrisPanel() {

        juego = new Juego();

        setPreferredSize(
                new Dimension(520, 650)
        );

        setBackground(fondo);

        setFocusable(true);

        addKeyListener(this);

        timer = new Timer(500, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        dibujarTablero(g2);
        dibujarPieza(g2);
        dibujarPanelLateral(g2);

        if (juego.isPausado()) {
            dibujarPausa(g2);
        }

        if (juego.isGameOver()) {
            dibujarGameOver(g2);
        }

        g2.dispose();
    }

    private void dibujarTablero(Graphics2D g) {

        int offsetX = 20;
        int offsetY = 30;

        g.setColor(fondoTablero);

        g.fillRoundRect(
                offsetX,
                offsetY,
                Tablero.COLUMNAS * TAM_CELDA,
                Tablero.FILAS * TAM_CELDA,
                15,
                15
        );

        for (int fila = 0; fila < Tablero.FILAS; fila++) {

            for (int columna = 0;
                 columna < Tablero.COLUMNAS;
                 columna++) {

                int valor =
                        juego.getTablero()
                                .getCelda(fila, columna);

                int x =
                        offsetX + columna * TAM_CELDA;

                int y =
                        offsetY + fila * TAM_CELDA;

                if (valor != 0) {

                    dibujarCelda(
                            g,
                            x,
                            y,
                            obtenerColor(valor)
                    );

                } else {

                    g.setColor(grid);

                    g.drawRect(
                            x,
                            y,
                            TAM_CELDA,
                            TAM_CELDA
                    );
                }
            }
        }
    }

    private void dibujarPieza(Graphics2D g) {

        if (juego.isGameOver()) {
            return;
        }

        Pieza pieza =
                juego.getPiezaActual();

        int[][] forma =
                pieza.getForma();

        int offsetX = 20;
        int offsetY = 30;

        for (int fila = 0; fila < forma.length; fila++) {

            for (int columna = 0;
                 columna < forma[fila].length;
                 columna++) {

                if (forma[fila][columna] != 0) {

                    int x =
                            offsetX
                            + (pieza.getX() + columna)
                            * TAM_CELDA;

                    int y =
                            offsetY
                            + (pieza.getY() + fila)
                            * TAM_CELDA;

                    dibujarCelda(
                            g,
                            x,
                            y,
                            obtenerColor(
                                    forma[fila][columna]
                            )
                    );
                }
            }
        }
    }

    private void dibujarCelda(
            Graphics2D g,
            int x,
            int y,
            Color color) {

        g.setColor(color);

        g.fillRoundRect(
                x + 2,
                y + 2,
                TAM_CELDA - 4,
                TAM_CELDA - 4,
                7,
                7
        );

        g.setColor(color.brighter());

        g.drawLine(
                x + 5,
                y + 5,
                x + TAM_CELDA - 7,
                y + 5
        );

        g.setColor(color.darker());

        g.drawLine(
                x + 5,
                y + TAM_CELDA - 6,
                x + TAM_CELDA - 6,
                y + TAM_CELDA - 6
        );
    }

    private Color obtenerColor(int valor) {

        PiezaTipo[] tipos =
                PiezaTipo.values();

        if (valor >= 1 && valor <= tipos.length) {
            return tipos[valor - 1].getColor();
        }

        return Color.WHITE;
    }

    private void dibujarPanelLateral(Graphics2D g) {

        int x = 340;

        g.setColor(Color.WHITE);

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );

        g.drawString(
                "TETRIS",
                x,
                70
        );

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        g.drawString(
                "PUNTOS",
                x,
                120
        );

        g.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        20
                )
        );

        g.drawString(
                String.valueOf(juego.getPuntuacion()),
                x,
                150
        );

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        g.drawString(
                "LINEAS",
                x,
                200
        );

        g.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        20
                )
        );

        g.drawString(
                String.valueOf(juego.getLineas()),
                x,
                230
        );

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        g.drawString(
                "NIVEL",
                x,
                280
        );

        g.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        20
                )
        );

        g.drawString(
                String.valueOf(juego.getNivel()),
                x,
                310
        );

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        g.drawString(
                "PROXIMA",
                x,
                370
        );

        dibujarProximaPieza(g, x, 390);

        g.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        g.drawString(
                "CONTROLES",
                x,
                490
        );

        g.drawString(
                "← →  Mover",
                x,
                515
        );

        g.drawString(
                "↑     Rotar",
                x,
                535
        );

        g.drawString(
                "↓     Bajar",
                x,
                555
        );

        g.drawString(
                "SPACE  Drop",
                x,
                575
        );

        g.drawString(
                "P      Pausa",
                x,
                595
        );

        g.drawString(
                "R      Reiniciar",
                x,
                615
        );
    }

    private void dibujarProximaPieza(
            Graphics2D g,
            int x,
            int y) {

        int[][] forma =
                juego.getProximaPieza().getForma();

        Color color =
                juego.getProximaPieza().getColor();

        int tamanho = 22;

        for (int fila = 0; fila < forma.length; fila++) {

            for (int columna = 0;
                 columna < forma[fila].length;
                 columna++) {

                if (forma[fila][columna] != 0) {

                    int px =
                            x + columna * tamanho;

                    int py =
                            y + fila * tamanho;

                    g.setColor(color);

                    g.fillRoundRect(
                            px,
                            py,
                            tamanho - 2,
                            tamanho - 2,
                            5,
                            5
                    );
                }
            }
        }
    }

    private void dibujarPausa(Graphics2D g) {

        g.setColor(
                new Color(0, 0, 0, 170)
        );

        g.fillRect(
                0,
                0,
                getWidth(),
                getHeight()
        );

        g.setColor(Color.WHITE);

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        40
                )
        );

        g.drawString(
                "PAUSA",
                170,
                300
        );
    }

    private void dibujarGameOver(Graphics2D g) {

        g.setColor(
                new Color(0, 0, 0, 190)
        );

        g.fillRect(
                0,
                0,
                getWidth(),
                getHeight()
        );

        g.setColor(Color.WHITE);

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        32
                )
        );

        g.drawString(
                "GAME OVER",
                80,
                280
        );

        g.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );

        g.drawString(
                "Presiona R para reiniciar",
                75,
                315
        );
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (!juego.isPausado() &&
            !juego.isGameOver()) {

            juego.bajar();

            atualizarVelocidad();

            repaint();
        }
    }

    private void atualizarVelocidad() {

        int nivel = juego.getNivel();

        int velocidad =
                Math.max(
                        100,
                        500 - (nivel - 1) * 45
                );

        timer.setDelay(velocidad);
    }

    @Override
    public void keyPressed(KeyEvent e) {

        switch (e.getKeyCode()) {

            case KeyEvent.VK_LEFT:
                juego.moverIzquierda();
                break;

            case KeyEvent.VK_RIGHT:
                juego.moverDerecha();
                break;

            case KeyEvent.VK_DOWN:
                juego.bajar();
                break;

            case KeyEvent.VK_UP:
                juego.rotar();
                break;

            case KeyEvent.VK_SPACE:
                juego.caidaInstantanea();
                break;

            case KeyEvent.VK_P:
                juego.cambiarPausa();
                break;

            case KeyEvent.VK_R:

                if (juego.isGameOver()) {
                    juego.reiniciar();
                    timer.setDelay(500);
                }

                break;
        }

        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}