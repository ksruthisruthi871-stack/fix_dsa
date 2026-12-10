
import java.util.Scanner;

public class Intersection {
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

        int[] intersection = new int[Math.min(n, m)];
        int count = 0;

        for (int i = 0; i < n; i++) {
            boolean alreadyAdded = false;

            for (int j = 0; j < count; j++) {
                if (intersection[j] == a[i]) {
                    alreadyAdded = true;
                    break;
                }
            }

            if (alreadyAdded) {
                continue;
            }

            for (int j = 0; j < m; j++) {
                if (a[i] == b[j]) {
                    intersection[count++] = a[i];
                    break;
                }
            }
        }

        System.out.println("Intersection:");

        for (int i = 0; i < count; i++) {
            System.out.print(intersection[i] + " ");
        }

        if (count == 0) {
            System.out.println("No common elements");
        }

        sc.close();
    }
}
