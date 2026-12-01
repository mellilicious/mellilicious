import java.util.Scanner;

public class Station {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("*** Wetterstation ***");

        System.out.print("Anzahl Sensoren: ");
        int sensorCount = scanner.nextInt();
        System.out.print("Anzahl Tage: ");
        int days = scanner.nextInt();
        System.out.println();

        WeatherStation station = new WeatherStation(sensorCount, days);
        for (int i = 0; i < days; i++) {
            station.recordDay();
        }
        station.printReport();
    }
}
