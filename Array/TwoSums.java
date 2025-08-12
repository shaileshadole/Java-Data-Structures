public class TwoSums {

    public static int[] twosum(int nums[], int target){

        int[] array = new int[2];

        for(int i = 0; i<nums.length; i++){
            for(int j = i+1; j<nums.length; j++){
                if((nums[i]+nums[j]) == target){
                    System.out.println("Numbers are " + nums[i] + " and " + nums[j]);
                    System.out.println("And the addtion is " + (nums[i]+nums[j]));

                    array[0] = nums[i];
                    array[1] = nums[j];
                }
            }
        }

        return array;
    }



    public static void main(String[] args) {
        int nums[] = {1, 2, 3, 4, 5};
        int target = 9;

        int[] araara = twosum(nums, target);

        for(int i=0; i<2; i++){
            System.out.print(araara[i]+ " "); 
        }
    }
}
