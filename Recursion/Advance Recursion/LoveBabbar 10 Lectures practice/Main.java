//Stairs problem

public class Main{
    
    public static int ways(int i, int n){
        
        if(i == n - 1){
            return 1;
        }

        if(i == n - 2){
            return 2;
        }

        //recursion
        return  ways(i + 1, n) + ways(i + 2, n);
        
    }

    // public static int ways(int n){
    //     if(n == 1){
    //         return 1;
    //     }
    //     if(n == 2){
    //         return 2;
    //     }

    //     return ways(n - 1) + ways(n - 2);
    // }

    public static int ways(int n){
        if(n < 0){
            return 0;
        }if(n == 0){
            return 1;
        }

        return ways(n - 1) + ways(n - 2);
    }

    public static void main(String[] args) {

        System.out.println(ways(0, 10));
        System.out.println(ways(10));


    }
}