
import java.util.Scanner;

public class SubArrSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        int left = 0;
        int sum = 0;
        boolean found = false;

        for (int right = 0; right < n; right++) {
            sum += a[right];

            while (sum > k && left <= right) {
                sum -= a[left];
                left++;
            }

            if (sum == k) {
                System.out.println("Subarray found:");

                for (int i = left; i <= right; i++) {
                    System.out.print(a[i] + " ");
                }

                System.out.println();
                System.out.println("Starting index: " + left);
                System.out.println("Ending index: " + right);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No subarray found");
        }

        sc.close();
    }
}
