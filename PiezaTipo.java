import java.awt.Color;

public enum PiezaTipo {

        C(
                        new int[][] {
                                        { 0, 1, 0 },
                                        { 1, 1, 1 },
                                        { 0, 1, 0 }
                        },
                        new Color(255, 0, 0)),

        I(
                        new int[][] {
                                        { 1, 1, 1, 1 }
                        },
                        new Color(0, 220, 255)),

        J(
                        new int[][] {
                                        { 2, 0, 0 },
                                        { 2, 2, 2 }
                        },
                        new Color(50, 100, 255)),

        L(
                        new int[][] {
                                        { 0, 0, 3 },
                                        { 3, 3, 3 }
                        },
                        new Color(255, 145, 40)),

        O(
                        new int[][] {
                                        { 4, 4 },
                                        { 4, 4 }
                        },
                        new Color(255, 220, 40)),

        S(
                        new int[][] {
                                        { 0, 5, 5 },
                                        { 5, 5, 0 }
                        },
                        new Color(60, 220, 110)),

        T(
                        new int[][] {
                                        { 0, 6, 0 },
                                        { 6, 6, 6 }
                        },
                        new Color(190, 80, 255)),

        Z(
                        new int[][] {
                                        { 7, 7, 0 },
                                        { 0, 7, 7 }
                        },
                        new Color(255, 70, 80));

        private final int[][] forma;
        private final Color color;

        PiezaTipo(int[][] forma, Color color) {
                this.forma = forma;
                this.color = color;
        }

        public int[][] getForma() {
                return forma;
        }

        public Color getColor() {
                return color;
        }
}