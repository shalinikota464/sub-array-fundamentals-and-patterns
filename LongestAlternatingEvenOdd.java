
public class LongestAlternatingEvenOdd {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 6, 7, 8};

        int currentLength = 1;
        int maxLength = 1;

        int start = 0;
        int maxStart = 0;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] % 2 != arr[i - 1] % 2) {

                currentLength++;

            } else {

                currentLength = 1;
                start = i;
            }

            if (currentLength > maxLength) {

                maxLength = currentLength;
                maxStart = start;
            }
        }

        System.out.println("Longest Length: " + maxLength);

        System.out.print("Subarray: ");

        for (int i = maxStart;
             i < maxStart + maxLength; i++) {

            System.out.print(arr[i] + " ");
        }
    }
}
