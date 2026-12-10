public class SuffixSumIndex {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int k = 3;

        int sum = 0;

        for (int i = arr.length-k; i < arr.length; i++) {
            sum = sum+arr[i];
        }

        System.out.println("Suffix Sum: " + sum);
    }
}