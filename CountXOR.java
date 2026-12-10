import java.util.*;

public class CountXOR {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int xor = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {

            xor = xor ^ arr[i];

            int remaining = xor ^ k;

            if (map.containsKey(remaining)) {
                count += map.get(remaining);
            }

            map.put(xor, map.getOrDefault(xor, 0) + 1);
        }

        System.out.println("Count: " + count);
    }
}