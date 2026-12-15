
import java.util.HashMap;

public class MaximumDistinctSubarray {
    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 3, 4, 2, 3};
        int k = 4;

        HashMap<Integer, Integer> map = new HashMap<>();

        int distinctCount = 0;
        int maxDistinct = 0;
        int start = 0;

        for (int i = 0; i < arr.length; i++) {

            map.put(arr[i],
                map.getOrDefault(arr[i], 0) + 1);

            if (map.get(arr[i]) == 1) {
                distinctCount++;
            }

            if (i >= k) {

                int remove = arr[i - k];

                map.put(remove, map.get(remove) - 1);

                if (map.get(remove) == 0) {
                    map.remove(remove);
                    distinctCount--;
                }
            }

            if (i >= k - 1 && distinctCount > maxDistinct) {

                maxDistinct = distinctCount;
                start = i - k + 1;
            }
        }

        System.out.println("Maximum Distinct Count: " + maxDistinct);

        System.out.print("Subarray: ");

        for (int i = start; i < start + k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
