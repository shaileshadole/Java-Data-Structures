class Solution {
    public static void moveZeroes(int[] nums) {
        
        int z = 0;

        for(int i=0; i<nums.length; i++){
            z=i;
            if(nums[i] == 0){
                while(nums[z] != 0){
                    z++;
                }
                nums[i] = nums[z];
                nums[z] = 0;
            }

        }

        System.out.println("Printing New Array");
        for(int i=0; i<nums.length; i++){
            System.out.print(nums[i] + " ");
        }








    }

    public static void main(String[] args) {
        int[] nums = {0,1,0,3,12};
        moveZeroes(nums);
    }
}