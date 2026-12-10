import java.util.Scanner;

public class DiffPreSuf {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        int total = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            total += arr[i];
        }

        int leftSum = 0;
        int minDiff = Integer.MAX_VALUE;
        int index = -1;

        for (int i = 0; i < n; i++) {

            int rightSum = total - leftSum - arr[i];

            int diff = Math.abs(leftSum - rightSum);

            if (diff < minDiff) {
                minDiff = diff;
                index = i;
            }

            leftSum += arr[i];
        }

        System.out.println("Index: " + index);
        System.out.println("Minimum Difference: " + minDiff);
    }
}