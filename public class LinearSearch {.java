public class LinearSearch {
    public static void main(String[] args) {
        int[] array = {23, 67, 4, 89, 31, 55, 12};
        int target = 89;
        
        int totalSteps = 0;
        int foundIndex = -1;
        boolean isFound = false;

        for (int i = 0; i < array.length; i++) {
            totalSteps++;
            System.out.println("Step " + totalSteps + ": Checking index " + i + ", Value = " + array[i]);
            
            if (array[i] == target) {
                foundIndex = i;
                isFound = true;
                break;
            }
        }

        if (isFound) {
            System.out.println("Found");
            System.out.println("Index: " + foundIndex);
        } else {
            System.out.println("Not Found");
        }
        System.out.println("Total steps taken: " + totalSteps);
    }
}