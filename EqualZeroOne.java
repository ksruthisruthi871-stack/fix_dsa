import java.util.*;

public class EqualZeroOne {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int sum = 0;
        int maxLength = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 0) {
                sum--;
            } else {
                sum++;
            }

            if (map.containsKey(sum)) {

                int length = i - map.get(sum);

                if (length > maxLength) {
                    maxLength = length;
                }

            } else {
                map.put(sum, i);
            }
        }

        System.out.println("Maximum Length: " + maxLength);
    }
}