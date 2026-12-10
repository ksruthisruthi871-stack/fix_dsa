
import java.util.Scanner;

public class RemovDup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int count = 0;

        for (int i = 0; i < n; i++) {
            boolean duplicate = false;

            for (int j = 0; j < count; j++) {
                if (a[i] == a[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                a[count] = a[i];
                count++;
            }
        }

        System.out.println("Unique elements:");

        for (int i = 0; i < count; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}
