
import java.util.Scanner;

public class Indice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        boolean found = false;

        System.out.println("Indices:");

        for (int i = 0; i < n; i++) {
            if (a[i] == k) {
                System.out.print(i + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }

        sc.close();
    }
}
