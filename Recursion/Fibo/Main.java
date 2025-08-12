public class Main{
    
    public static void fibo(int i, int n, int prev, int next){
        if(i == n+1){
            return;
        }    

        int c = prev + next;
        System.out.println(c);
        

        fibo(i+1, n, next, c);
    }
    
    
    public static void main(String[] args) {
        System.out.println(0);
        System.out.println(1);
        fibo(3, 10, 0, 1);
    }
}