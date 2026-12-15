
public class CountOddSubarrays {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 2, 7, 9};

        int count = 0;
        int oddCount = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 != 0) {

                oddCount++;
                count += oddCount;

            } else {

                oddCount = 0;
            }
        }

        System.out.println("Odd Subarrays Count: " + count);
    }
}
