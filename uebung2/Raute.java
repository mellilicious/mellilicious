import java.util.Scanner;

public class Raute {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("h: ");
        int h = scanner.nextInt();
        System.out.print("c: ");
        char c = scanner.next().charAt(0);

        if (h <= 0 || h % 2 == 0) {
            System.out.println("Invalid number!");
        } else {
            int mitte = h / 2;
            for (int zeile = 0; zeile < h; zeile++) {
                // k = wie viele Zeichen links/rechts von c in dieser Zeile stehen
                int k = mitte - Math.abs(zeile - mitte);

                // Leerzeichen
                for (int s = 0; s < mitte - k; s++) {
                    System.out.print(" ");
                }
                // linke Hälfte aufsteigend bis c (z.B. D E F G H)
                for (int i = k; i >= 0; i--) {
                    System.out.print((char) (c - i));
                }
                // rechte Hälfte absteigend (z.B. G F E D)
                for (int i = 1; i <= k; i++) {
                    System.out.print((char) (c - i));
                }
                System.out.println();
            }
        }

        scanner.close();
    }
}
