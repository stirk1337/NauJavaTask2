import java.util.Random;
import java.util.Scanner;

public class ArrayAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter the number of array elements: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("The array cannot be empty or have a negative size.");
            return;
        }

        int[] numbers = new int[n];
        int sum = 0;

        System.out.println("Generated array:");

        for (int i = 0; i < n; i++) {
            numbers[i] = random.nextInt(201) - 100;
            System.out.print(numbers[i] + " ");
            sum += numbers[i];
        }

        double average = (double) sum / n;

        System.out.println("\nAverage value of array elements: " + average);
    }
}
