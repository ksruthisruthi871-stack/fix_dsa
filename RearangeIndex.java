import java.util.Scanner;

public class RearangeIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        int[] result = new int[n];
        boolean[] used = new boolean[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        boolean valid = true;

        for (int i = 0; i < n; i++) {
            if (a[i] < 0 || a[i] >= n || used[a[i]]) {
                valid = false;
                break;
            }

            used[a[i]] = true;
            result[a[i]] = i;
        }

        if (valid) {
            System.out.println("Rearranged array:");

            for (int i = 0; i < n; i++) {
                System.out.print(result[i] + " ");
            }
        } else {
            System.out.println("Invalid array: indices must be unique and between 0 and n-1");
        }

        sc.close();
    }
}