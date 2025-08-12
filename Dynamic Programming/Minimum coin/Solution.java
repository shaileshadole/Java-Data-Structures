public class Solution{
    
    public static int array[] = {1, 2, 5};
    public static int min = Integer.MAX_VALUE;

    public static int solve(int coin, int target){

        //base case
        if(target == 0){
            System.out.println(coin);
            min = Math.min(coin, min);
            return coin;
        }

        if(target < 0){
            return -1;
        }

        
        for(int ch : array){
            solve(coin + 1, target - ch);
        }

        return -1;
    }
    
    public static void main(String[] args) {
        
        solve(0, 21);
        System.out.println("\n\n\n%%%%%%%%%");
        System.out.println("Answer is " + min);
    }
}