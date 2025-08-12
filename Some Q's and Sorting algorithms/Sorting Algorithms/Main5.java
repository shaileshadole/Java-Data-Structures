public class Main5 {

    public static void quickSort(int[] nums, int lb, int ub) {
        if (lb < ub) {
            int location = partition(nums, lb, ub);
            quickSort(nums, lb, location - 1);
            quickSort(nums, location + 1, ub);
        }
    }

    public static int partition(int[] nums, int lb, int ub) {
        int pivot = nums[lb]; // Choose the first element as the pivot
        int start = lb + 1;   // Start from the next element
        int end = ub;         // End pointer starts at the last element

        while (start <= end) {
            // Move start forward until an element larger than the pivot is found
            while (start <= end && nums[start] <= pivot) {
                start++;
            }
            // Move end backward until an element smaller than or equal to the pivot is found
            while (start <= end && nums[end] > pivot) {
                end--;
            }
            // Swap elements if start is still less than end
            if (start < end) {
                int temp = nums[start];
                nums[start] = nums[end];
                nums[end] = temp;
            }
        }

        // Place the pivot in the correct position
        int temp2 = nums[lb];
        nums[lb] = nums[end];
        nums[end] = temp2;

        return end; // Return the pivot index
    }

    public static void main(String[] args) {
        int[] nums = {5, 6, 8, 1, 9, 2};

        System.out.println("Initial Array");
        for (int ch : nums) {
            System.out.print(ch + " ");
        }

        quickSort(nums, 0, nums.length - 1); // Corrected upper bound

        System.out.println("\n\nFinal Array");
        for (int ch : nums) {
            System.out.print(ch + " ");
        }
    }
}
