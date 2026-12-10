
import java.util.Scanner;

public class DupEle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Duplicate elements:");

        boolean found = false;

        for (int i = 0; i < n; i++) {
            boolean alreadyPrinted = false;

            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted) {
                continue;
            }

            for (int j = i + 1; j < n; j++) {
                if (a[i] == a[j]) {
                    System.out.print(a[i] + " ");
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("No duplicates found");
        }

        sc.close();
    }
}
