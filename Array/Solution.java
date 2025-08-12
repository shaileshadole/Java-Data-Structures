//remove required number from the array

import java.util.Arrays;

public class Solution {

    public int removeElement(int[] nums, int val) {

        //Printing the array
        System.out.println("\nInitial Array");
        for( int i = 0; i < nums.length; i++ ){
            System.out.print("["+ nums[i] +"] ");
        }
        System.out.println("\n");

        int repeated = 0;
        int k = 0;

        //Replacing with 999
        for (int i = 0; i < nums.length; i++) {
            if (val == nums[i]) {
                nums[i]=999;
                repeated++;
            }
        }

        //Printing the array
        for( int i = 0; i < nums.length; i++ ){
            System.out.print("["+ nums[i] +"] ");
        }


        //After Sorting
        Arrays.sort(nums);
        System.out.println("\n\nAfter sorting");
        for( int i = 0; i < nums.length; i++ ){
            System.out.print("["+ nums[i] +"] ");
        }


        int newLength = nums.length - repeated;
        int[] newArray = new int[newLength];


        //Creating New Array
        for( int i = 0; i < newLength; i++){
            newArray[i] = nums[i];
        }

        //modify nums array
        for( int i = 0; i < newLength; i++){
             nums[i] = newArray[i];
             k++;
        }


        //Printing the array
        System.out.println("\n\nFinal Array");
        for( int i = 0; i < newArray.length; i++ ){
            System.out.print("["+ newArray[i] +"] ");
        }


        return k;
    }

    public static void main(String[] args) {

        Solution sol = new Solution();

        int[] nums = { 0, 1, 2, 2, 3, 0, 4, 2 }; // Input array
        int val = 2; // Value to remove
        int[] expectedNums = { 0, 1, 4, 0, 3, 99, 99, 99 }; // The expected answer with correct length.
        // It is sorted with no values equaling val.

        int k = sol.removeElement(nums, val); // Calls your implementation

        // assert k == expectedNums.length;
        // sort(nums, 0, k); // Sort the first k elements of nums
        // for (int i = 0; i < actualLength; i++) {
        // assert nums[i] == expectedNums[i];
    }
}
