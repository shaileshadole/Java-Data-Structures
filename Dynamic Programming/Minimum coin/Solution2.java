public class Solution2 {
    
    public static int[] dp = new int[12]; 

    public static int solveRec(int[] num, int x){   
        //base case
        if(x == 0){
            return 0;
        }

        if(x < 0){
            return Integer.MAX_VALUE;
        }

        int mini = Integer.MAX_VALUE;
        for(int i = 0; i < num.length; i++){
            
            int ans = -1;
            if (x - num[i] >= 0) {
                if (dp[x - num[i]] == -1) {
                    dp[x - num[i]] = solveRec(num, x - num[i]);
                }
                ans = dp[x - num[i]];
            }


            if(ans != Integer.MAX_VALUE){
                mini = Math.min(mini, 1+ans);
            }
        }

        return mini;
    }

    public static int minimumElements(int[] num, int x){

        int ans = solveRec(num, x);
        if(ans == Integer.MAX_VALUE){
            return -1;
        }
        return ans;
    }
    
    
    public static void main(String[] args) {
        
        int[] nums = {1, 2, 5};

        for(int i = 0; i < dp.length; i++){
            dp[i] = -1;
        }

        System.out.println(minimumElements(nums, 11));

    }
}
