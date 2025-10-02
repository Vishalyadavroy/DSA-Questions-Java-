import java.util.Scanner;

public class KadaneAlgoMaxSumSubarray {

    public static void kadane(int numbers[]) {
        int curr = 0;
        int maxsum = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            curr = curr + numbers[i];

            // Standard Kadane reset
            if (curr < 0) {
                curr = 0;
            }

            maxsum = Math.max(maxsum, curr);
        }

        // ✅ If all elements are negative, maxsum will be 0, 
        // so we take the maximum element from the array
        if (maxsum == 0) {
            maxsum = numbers[0];
            for (int i = 1; i < numbers.length; i++) {
                if (numbers[i] > maxsum) {
                    maxsum = numbers[i];
                }
            }
        }

        System.out.println("Our max subarray sum is: " + maxsum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Example 1: mixed numbers
        int arr1[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        kadane(arr1);

        // Example 2: all negative numbers
        int arr2[] = {-5, -2, -9, -7};
        kadane(arr2);
    }
}
