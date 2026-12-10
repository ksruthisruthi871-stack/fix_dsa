import java.util.*;

public class SumDivi {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        if (k <= 0) {
            System.out.println("K must be positive");
            return;
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        long sum = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {

            sum += arr[i];

            int remainder = (int) ((sum % k + k) % k);

            count += map.getOrDefault(remainder, 0);

            map.put(remainder,
                map.getOrDefault(remainder, 0) + 1);
        }

        System.out.println("Count: " + count);
    }
}