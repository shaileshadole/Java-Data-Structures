public class Main{
    
    public static int ans = 1;

    public static void powFun(int i, int n, int pow){

        ans = ans * n;
       
        if(i == pow){
            System.out.println(ans);
            return;
        }
        
        powFun(i+1, n, pow);
    }
    
    
    public static void main(String[] args) {
        
        powFun(1, 2, 10);
    }
}