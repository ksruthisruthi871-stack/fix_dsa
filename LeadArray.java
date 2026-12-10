
import java.util.Scanner;

public class LeadArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int maxRight = a[n - 1];

        System.out.println("Leaders:");

        System.out.print(maxRight + " ");

        for (int i = n - 2; i >= 0; i--) {
            if (a[i] > maxRight) {
                maxRight = a[i];
                System.out.print(maxRight + " ");
            }
        }

        sc.close();
    }
}
