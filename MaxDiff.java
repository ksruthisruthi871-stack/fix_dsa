
import java.util.Scanner;

public class MaxDiff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        if (n < 2) {
            System.out.println("At least two elements are required");
        } else {
            int minElement = a[0];
            int maxDifference = a[1] - a[0];

            for (int i = 1; i < n; i++) {
                int difference = a[i] - minElement;

                if (difference > maxDifference) {
                    maxDifference = difference;
                }

                if (a[i] < minElement) {
                    minElement = a[i];
                }
            }

            System.out.println("Maximum difference: " + maxDifference);
        }

        sc.close();
    }
}
