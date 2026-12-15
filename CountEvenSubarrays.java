
public class CountEvenSubarrays {
    public static void main(String[] args) {

        int[] arr = {2, 4, 3, 6, 8};

        int count = 0;
        int evenCount = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 == 0) {

                evenCount++;
                count += evenCount;

            } else {

                evenCount = 0;
            }
        }

        System.out.println("Even Subarrays Count: " + count);
    }
}
