import java.util.Scanner;

public class Zahlentreppe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("n: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number!");
        } else {
            int zahl = 1;
            for (int zeile = 1; zeile <= n; zeile++) {          // äußere Schleife: Zeilen
                for (int spalte = 1; spalte <= zeile; spalte++) { // innere Schleife: Zahlen pro Zeile
                    System.out.print(zahl);
                    if (spalte < zeile) {
                        System.out.print(" ");
                    }
                    zahl++;
                }
                System.out.println();
            }
        }

        scanner.close();
    }
}
