
import java.util.Scanner;
import java.util.HashMap;

public class NonRepeat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int i = 0; i < n; i++) {
            frequency.put(a[i],
                frequency.getOrDefault(a[i], 0) + 1);
        }

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (frequency.get(a[i]) == 1) {
                System.out.println("First non-repeating element: " + a[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating element");
        }

        sc.close();
    }
}
