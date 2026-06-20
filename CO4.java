import java.util.*;

public class RadixSortUID {

    static void countingSort(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++)
            count[(arr[i] / exp) % 10]++;

        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        System.arraycopy(output, 0, arr, 0, n);

        System.out.println("After pass exp=" + exp + ": " +
                Arrays.toString(arr));
    }

    static void radixSort(int[] arr) {
        int max = Arrays.stream(arr).max().getAsInt();

        for (int exp = 1; max / exp > 0; exp *= 10)
            countingSort(arr, exp);
    }

    public static void main(String[] args) {
        int[] uid = {329, 457, 657, 839, 436, 720, 355};

        System.out.println("Original: " + Arrays.toString(uid));
        radixSort(uid);
        System.out.println("Sorted: " + Arrays.toString(uid));
    }
}