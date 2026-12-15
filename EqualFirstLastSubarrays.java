
public class EqualFirstLastSubarrays {
    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 3, 2};

        System.out.println("Matching Subarrays:");

        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {

                if (arr[i] == arr[j]) {

                    for (int k = i; k <= j; k++) {
                        System.out.print(arr[k] + " ");
                    }

                    System.out.println();
                }
            }
        }
    }
}
