package DSA.LinearSearch;

public class Example {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7,8,32,10};
        int target = 32;
        int ans = linearSearch(nums, target);
        
        if (ans == -1) {
            System.out.println("Target not found in the array");
        } else {
            System.out.println("Target found at index: " + ans);
        }
    }

    static int linearSearch(int arr[], int target) {
        if (arr.length == 0) {
            return -1;
        }

        for (int index = 0; index < arr.length; index++) {
            int element = arr[index];
            if (element == target) {
                return index; // Return index when found
            }
        }
        
        return -1; // Return -1 when target not found
    }
}