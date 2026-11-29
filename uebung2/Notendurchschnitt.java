import java.util.Scanner;

public class Notendurchschnitt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int anzahl = 0;
        int summe = 0;
        int fuenfer = 0;
        int note;

        do {
            System.out.print("Mark " + (anzahl + 1) + ": ");
            note = scanner.nextInt();

            if (note >= 1 && note <= 5) {
                summe += note;
                anzahl++;
                if (note == 5) {
                    fuenfer++;
                }
            } else if (note != 0) {
                System.out.println("Invalid mark!");
            }
        } while (note != 0);

        double durchschnitt = 0;
        if (anzahl > 0) {
            durchschnitt = (double) summe / anzahl;
        }

        System.out.println("Average: " + String.format("%.2f", durchschnitt));
        System.out.println("Negative marks: " + fuenfer);

        scanner.close();
    }
}
