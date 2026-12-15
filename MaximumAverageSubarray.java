
public class MaximumAverageSubarray {
    public static void main(String[] args) {

        int[] arr = {1, 12, -5, -6, 50, 3};
        int k = 4;

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int maxSum = sum;
        int start = 0;

        for (int i = k; i < arr.length; i++) {

            sum = sum - arr[i - k] + arr[i];

            if (sum > maxSum) {
                maxSum = sum;
                start = i - k + 1;
            }
        }

        double average = (double) maxSum / k;

        System.out.println("Maximum Average: " + average);
        System.out.print("Subarray: ");

        for (int i = start; i < start + k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
