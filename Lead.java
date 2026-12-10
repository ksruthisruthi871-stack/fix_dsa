
import java.util.Scanner;

public class Lead {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int[] leaders = new int[n];
        int count = 0;
        int maxRight = a[n - 1];

        leaders[count++] = maxRight;

        for (int i = n - 2; i >= 0; i--) {
            if (a[i] > maxRight) {
                maxRight = a[i];
                leaders[count++] = maxRight;
            }
        }

        System.out.println("Leaders:");

        for (int i = count - 1; i >= 0; i--) {
            System.out.print(leaders[i] + " ");
        }

        sc.close();
    }
}
