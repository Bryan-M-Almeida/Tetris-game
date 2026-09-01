import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Tetris {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame ventana = new JFrame("Tetris");

            TetrisPanel juego = new TetrisPanel();

            ventana.setContentPane(juego);

            ventana.setDefaultCloseOperation(
                    JFrame.EXIT_ON_CLOSE);

            ventana.pack();

            ventana.setLocationRelativeTo(null);

            ventana.setResizable(false);

            ventana.setVisible(true);

            juego.requestFocusInWindow();
        });
    }
}