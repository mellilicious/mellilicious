public class Pyramide {
    public static void main(String[] args) {
        final int ROWS = 6;

        for (int i = 0; i < ROWS; i++) {
            // Leerzeichen vor den Sternen
            for (int s = 0; s < ROWS - 1 - i; s++) {
                System.out.print(" ");
            }
            // Sterne: 1, 3, 5, 7, ...
            for (int k = 0; k < 2 * i + 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
