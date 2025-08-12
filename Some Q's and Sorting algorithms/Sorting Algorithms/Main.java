//bubble Sort

public class Main{
    
    
    public static void sort(int[] nums){
        for(int i = 0; i < nums.length; i++){
            for(int j = 0; j < nums.length - i - 1; j++){

                if(nums[j] > nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }
    }
    
    
    public static void main(String[] args) {
        
        int[] nums = {5, 6, 8, 1, 9, 2};

        System.out.println("Initial Array");
        for(int ch : nums){
            System.out.print(ch + " ");
        }

        sort(nums);

        System.out.println("\n\nFinal Array");
        for(int ch : nums){
            System.out.print(ch + " ");
        }
    }
}