import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] array = {64, 25, 12, 22, 11};
        int totalSwaps = 0;

        System.out.println("Array before sorting: " + Arrays.toString(array));

        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Swap elements
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    totalSwaps++;
                    System.out.println("Array after swap: " + Arrays.toString(array));
                }
            }
        }

        System.out.println("Total swaps: " + totalSwaps);
        System.out.println("Print final sorted array: " + Arrays.toString(array));
    }
}