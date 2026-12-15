
import java.util.HashMap;
import java.util.HashSet;

public class ShortestCoveringSubarray {
    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 3, 1, 4, 2};

        HashSet<Integer> distinct = new HashSet<>();

        for (int num : arr) {
            distinct.add(num);
        }

        int required = distinct.size();

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int minLength = arr.length + 1;

        int start = 0;
        int formed = 0;

        for (int right = 0; right < arr.length; right++) {

            int num = arr[right];

            map.put(num, map.getOrDefault(num, 0) + 1);

            if (map.get(num) == 1) {
                formed++;
            }

            while (formed == required) {

                int length = right - left + 1;

                if (length < minLength) {
                    minLength = length;
                    start = left;
                }

                int remove = arr[left];

                map.put(remove, map.get(remove) - 1);

                if (map.get(remove) == 0) {
                    formed--;
                }

                left++;
            }
        }

        System.out.println("Shortest Length: " + minLength);

        System.out.print("Subarray: ");

        for (int i = start; i < start + minLength; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
