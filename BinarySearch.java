import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        int[] array = {4, 12, 23, 31, 55, 67, 89};
        int target = 12;

        int left = 0;
        int right = array.length - 1;
        int totalSteps = 0;
        boolean isFound = false;

        while (left <= right) {
            totalSteps++;
            int mid = left + (right - left) / 2;
            System.out.println("Step " + totalSteps + ": Left=" + left + ", Right=" + right + ", Mid=" + mid + ", Value=" + array[mid]);

            if (array[mid] == target) {
                isFound = true;
                break;
            } else if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (isFound) {
            System.out.println("Found");
        } else {
            System.out.println("Not Found");
        }
        System.out.println("Total steps taken: " + totalSteps);
    }
}