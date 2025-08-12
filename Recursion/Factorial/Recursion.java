public class Recursion{
    
    public static void factorial(int n, int i, int fac){

        if(i == n+1){
            System.out.println(fac);
            return;
        }

        fac = fac * i;
        factorial(n, i+1, fac);
    }
    
    public static void main(String[] args) {
        
        factorial(5, 1, 1);
    }
}