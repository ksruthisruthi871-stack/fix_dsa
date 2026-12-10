import java.util.*;

public class ZeroSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> set = new HashSet<>();

        int sum = 0;
        boolean found = false;

        set.add(0);

        for (int i = 0; i < n; i++) {

            sum += arr[i];

            if (set.contains(sum)) {
                found = true;
                break;
            }

            set.add(sum);
        }

        if (found) {
            System.out.println("Zero Sum Subarray Exists");
        } else {
            System.out.println("Zero Sum Subarray Does Not Exist");
        }
    }
}