import java.util.Scanner;

public class HappyNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("n: ");
        int n = scanner.nextInt();

        // Iterieren, bis 1 (happy) oder 4 (Beginn des traurigen Zyklus) erreicht ist
        while (n != 1 && n != 4) {
            int summe = 0;
            while (n > 0) {
                int ziffer = n % 10;   // letzte Ziffer
                summe += ziffer * ziffer;
                n = n / 10;            // letzte Ziffer entfernen
            }
            n = summe;
        }

        if (n == 1) {
            System.out.println("Happy number!");
        } else {
            System.out.println("Sad number!");
        }

        scanner.close();
    }
}
