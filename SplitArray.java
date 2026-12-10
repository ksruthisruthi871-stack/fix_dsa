import java.util.Scanner;

public class SplitArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        int total = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            total += arr[i];
        }

        int prefix = 0;
        boolean found = false;

        for (int i = 0; i < n - 1; i++) {

            prefix += arr[i];

            if (prefix == total - prefix) {

                System.out.println("Possible");

                System.out.println("First Part: ");

                for (int j = 0; j <= i; j++) {
                    System.out.print(arr[j] + " ");
                }

                System.out.println("\nSecond Part: ");

                for (int j = i + 1; j < n; j++) {
                    System.out.print(arr[j] + " ");
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Not Possible");
        }
    }
}