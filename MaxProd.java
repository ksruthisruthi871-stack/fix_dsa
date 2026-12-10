
import java.util.Scanner;

public class MaxProd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int maxProduct = a[0];
        int minProduct = a[0];
        int result = a[0];

        for (int i = 1; i < n; i++) {

            if (a[i] < 0) {
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            maxProduct = Math.max(a[i], maxProduct * a[i]);

            minProduct = Math.min(a[i], minProduct * a[i]);

            result = Math.max(result, maxProduct);
        }

        System.out.println("Maximum product: " + result);

        sc.close();
    }
}
