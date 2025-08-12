//Selection Sort

public class Main2 {
    
    public static void sort(int[] nums){

        
        for(int i = 0; i < nums.length; i++){
            int minIndex = i;   

            for(int j = i; j < nums.length; j++){
                if(nums[j] < nums[minIndex]){
                    minIndex = j;
                }
            }

            int temp = nums[minIndex];
            nums[minIndex] = nums[i];
            nums[i] = temp;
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
