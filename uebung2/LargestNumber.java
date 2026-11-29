import java.util.Scanner;

public class LargestNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int count = 1;
        System.out.print("Number " + count + ": ");
        double number = scanner.nextDouble();

        if (number <= 0) {
            System.out.println("No number entered.");
        } else {
            double largest = number;
            while (number > 0) {
                if (number > largest) {
                    largest = number;
                }
                count++;
                System.out.print("Number " + count + ": ");
                number = scanner.nextDouble();
            }
            System.out.println("The largest number is " + String.format("%.2f", largest));
        }

        scanner.close();
    }
}
