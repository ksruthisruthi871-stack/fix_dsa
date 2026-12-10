
import java.util.Scanner;

public class MaxSub {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int currentSum = a[0];
        int maxSum = a[0];

        for (int i = 1; i < n; i++) {
            currentSum = Math.max(a[i], currentSum + a[i]);

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }

        System.out.println("Maximum subarray sum: " + maxSum);

        sc.close();
    }
}
