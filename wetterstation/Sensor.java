import java.util.Locale;

public class Sensor {
    public static final double MIN_VALID = -50.0;
    public static final double MAX_VALID = 60.0;

    private String name;
    private String location;
    private double[] measurements;
    private int count;
    private int errors;

    public Sensor(String name, String location, int capacity) {
        this.name = name;
        this.location = location;
        this.measurements = new double[capacity];
        this.count = 0;
        this.errors = 0;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public int getCount() {
        return count;
    }

    public boolean addMeasurement(double value) {
        if (value < MIN_VALID || value > MAX_VALID) {
            errors++;
            return false;
        }
        if (count >= measurements.length) {
            return false;
        }
        measurements[count] = value;
        count++;
        return true;
    }

    public double getAverage() {
        if (count == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += measurements[i];
        }
        return sum / count;
    }

    public double getMin() {
        if (count == 0) {
            return 0.0;
        }
        double min = measurements[0];
        for (int i = 1; i < count; i++) {
            if (measurements[i] < min) {
                min = measurements[i];
            }
        }
        return min;
    }

    public double getMax() {
        if (count == 0) {
            return 0.0;
        }
        double max = measurements[0];
        for (int i = 1; i < count; i++) {
            if (measurements[i] > max) {
                max = measurements[i];
            }
        }
        return max;
    }

    public int countAbove(double threshold) {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (measurements[i] >= threshold) {
                result++;
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "#%s (%s): n=%d | Min=%.2f | Max=%.2f | Avg=%.2f | Fehler=%d",
                name, location, count, getMin(), getMax(), getAverage(), errors);
    }
}
