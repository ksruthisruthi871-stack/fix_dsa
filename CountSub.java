import java.util.*;

public class CountSub {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        HashMap<Long, Integer> map = new HashMap<>();

        map.put(0L, 1);

        long sum = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {

            sum += arr[i];

            long remaining = sum - target;

            count += map.getOrDefault(remaining, 0);

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println("Count: " + count);
    }
}