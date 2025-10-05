import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class BubbleSortList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter the number of elements in the list: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("The list cannot be empty or have a negative size.");
            return;
        }

        ArrayList<Double> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            double value = -100 + (200 * random.nextDouble());
            list.add(value);
        }

        System.out.println("Original list:");
        printList(list);

        bubbleSort(list);

        System.out.println("\nSorted list:");
        printList(list);
    }

    private static void bubbleSort(ArrayList<Double> list) {
        int n = list.size();
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j) > list.get(j + 1)) {
                    double temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    private static void printList(ArrayList<Double> list) {
        for (Double value : list) {
            System.out.printf("%.2f ", value);
        }
        System.out.println();
    }
}
