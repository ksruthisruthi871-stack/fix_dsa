import java.util.*;

public class CountZero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashMap<Long, Integer> map = new HashMap<>();

        map.put(0L, 1);

        long sum = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {

            sum += arr[i];

            if (map.containsKey(sum)) {
                count += map.get(sum);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println("Zero Sum Subarrays: " + count);
    }
}