
import java.util.Scanner;

public class Union2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int[] b = new int[m];

        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        int[] union = new int[n + m];
        int count = 0;

        for (int i = 0; i < n; i++) {
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (union[j] == a[i]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                union[count++] = a[i];
            }
        }

        for (int i = 0; i < m; i++) {
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (union[j] == b[i]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                union[count++] = b[i];
            }
        }

        System.out.println("Union of arrays:");

        for (int i = 0; i < count; i++) {
            System.out.print(union[i] + " ");
        }

        sc.close();
    }
}
