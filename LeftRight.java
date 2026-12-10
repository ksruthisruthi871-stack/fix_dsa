import java.util.Scanner;

public class LeftRight {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        int total = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            total += arr[i];
        }

        int leftSum = 0;

        for (int i = 0; i < n; i++) {

            int rightSum = total - leftSum - arr[i];

            System.out.println(
                "Index " + i +
                " Left Sum: " + leftSum +
                " Right Sum: " + rightSum
            );

            leftSum += arr[i];
        }
    }
}