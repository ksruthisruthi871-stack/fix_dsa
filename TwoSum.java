
import java.util.Scanner;
import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            int complement = k - a[i];

            if (map.containsKey(complement)) {
                System.out.println("Pair: " + complement + " " + a[i]);
                System.out.println("Indices: " + map.get(complement) + " " + i);
                found = true;
                break;
            }

            map.put(a[i], i);
        }

        if (!found) {
            System.out.println("No pair found");
        }

        sc.close();
    }
}
