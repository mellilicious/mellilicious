import java.util.Locale;

public class WeatherStation {
    public static final String[] LOCATIONS = {"Dach", "Garten", "Keller", "Parkplatz"};
    public static final double ERROR_PROBABILITY = 0.1;
    public static final double HOT_DAY = 25.0;

    private Sensor[] sensors;
    private int day;

    public WeatherStation(int sensorCount, int capacity) {
        sensors = new Sensor[sensorCount];
        for (int i = 0; i < sensorCount; i++) {
            String name = "T" + (i + 1);
            String location = LOCATIONS[i % LOCATIONS.length];
            sensors[i] = new Sensor(name, location, capacity);
        }
        day = 0;
    }

    public void recordDay() {
        day++;
        System.out.println("--- Tag " + day + " ---");
        for (Sensor s : sensors) {
            double value;
            if (Math.random() < ERROR_PROBABILITY) {
                value = 999.0;
            } else if (s.getLocation().equals("Keller")) {
                value = 11.0 + Math.random() * (13.0 - 11.0);
            } else {
                value = 15.0 + Math.random() * (28.0 - 15.0);
            }

            String prefix = s.getName() + " (" + s.getLocation() + "): ";
            if (s.addMeasurement(value)) {
                System.out.println(prefix + String.format(Locale.US, "%.2f °C", value));
            } else if (value < Sensor.MIN_VALID || value > Sensor.MAX_VALID) {
                System.out.println(prefix + "Messfehler!");
            } else {
                System.out.println(prefix + "Speicher voll!");
            }
        }
        System.out.println();
    }

    public Sensor findWarmestSensor() {
        if (sensors.length == 0) {
            return null;
        }
        Sensor warmest = sensors[0];
        for (int i = 1; i < sensors.length; i++) {
            if (sensors[i].getAverage() > warmest.getAverage()) {
                warmest = sensors[i];
            }
        }
        return warmest;
    }

    public void printReport() {
        System.out.println("===== Wetterbericht (" + day + " Tage) =====");
        int hotCount = 0;
        for (Sensor s : sensors) {
            System.out.println(s);
            hotCount += s.countAbove(HOT_DAY);
        }
        Sensor warmest = findWarmestSensor();
        if (warmest != null) {
            System.out.println(String.format(Locale.US, "Wärmster Standort: %s (%s) mit %.2f °C",
                    warmest.getLocation(), warmest.getName(), warmest.getAverage()));
        }
        System.out.println(String.format(Locale.US, "Messungen >= %.1f °C: %d", HOT_DAY, hotCount));
    }
}
