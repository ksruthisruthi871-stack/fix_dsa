
import java.util.Scanner;

public class PairMin {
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

            // Bubble sort
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (a[j] > a[j + 1]) {
                        int temp = a[j];
                        a[j] = a[j + 1];
                        a[j + 1] = temp;
                    }
                }
            }

            int minDiff = Integer.MAX_VALUE;
            int first = a[0];
            int second = a[1];

            for (int i = 0; i < n - 1; i++) {
                int diff = a[i + 1] - a[i];

                if (diff < minDiff) {
                    minDiff = diff;
                    first = a[i];
                    second = a[i + 1];
                }
            }

            System.out.println("Pair: " + first + " " + second);
            System.out.println("Minimum difference: " + minDiff);
        }

        sc.close();
    }
}
