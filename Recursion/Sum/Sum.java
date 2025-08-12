public class Sum {

    public static int sum = 0;

    public static void fun(int n){
        if(n==0){
            System.out.println(sum);
            return;
        }

        sum = sum + n;
        fun(n-1);
    }
    
    
    
    public static void main(String[] args) {
        int n = 16;
        fun(n);
    }
}