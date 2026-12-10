
import java.util.Scanner;

public class SecSmall {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (a[i] < smallest) {
                second = smallest;
                smallest = a[i];
            } else if (a[i] < second && a[i] != smallest) {
                second = a[i];
            }
        }

        if (second == Integer.MAX_VALUE) {
            System.out.println("Second smallest element does not exist");
        } else {
            System.out.println("Second smallest: " + second);
        }

        sc.close();
    }
}
