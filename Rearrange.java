
import java.util.Scanner;

public class Rearrange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int[] positive = new int[n];
        int[] negative = new int[n];

        int p = 0;
        int q = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] > 0) {
                positive[p++] = a[i];
            } else if (a[i] < 0) {
                negative[q++] = a[i];
            }
        }

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < p && j < q) {
            a[k++] = positive[i++];
            a[k++] = negative[j++];
        }

        while (i < p) {
            a[k++] = positive[i++];
        }

        while (j < q) {
            a[k++] = negative[j++];
        }

        System.out.println("Rearranged array:");

        for (int x = 0; x < n; x++) {
            System.out.print(a[x] + " ");
        }

        sc.close();
    }
}
