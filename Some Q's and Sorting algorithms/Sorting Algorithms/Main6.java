//merge Sort

public class Main6 {
    
    public static void mergeSort(int[] nums, int start, int end){

        System.out.println("\n\nNow  Array");
        for (int i = start; i<end + 1; i++){
            System.out.print(nums[i] + " ");
        }
        
        //base condition
        if(start >= end){
            return;
        }

        int mid = (start+end)/2;
        mergeSort(nums, start, mid);
        mergeSort(nums, mid+1, end);

        // merge(nums, start, mid, end);
    }


    public static void merge(int[] nums, int start, int mid, int end){


    }
    
    public static void main(String[] args) {
        int[] nums = {5, 6, 8, 1, 9, 2};

        System.out.println("Initial Array");
        for (int ch : nums) {
            System.out.print(ch + " ");
        }

        mergeSort(nums, 0, nums.length - 1); // Corrected upper bound

        System.out.println("\n\nFinal Array");
        for (int ch : nums) {
            System.out.print(ch + " ");
        }
    }
}
