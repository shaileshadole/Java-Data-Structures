//maze problem

public class Main3 {
    
    public static int count= 0;

    public static void go(int x, int y, int n, int m){

        System.out.println("x = " + x + " y = " + y);
        //base condition
        if(x == n && y == m){
            count++;
            System.out.println("Pohochlo \n");
            return;
        }else if( x > n || y > m){
            return;
        }

        //recursion
        //go right
        go(x + 1, y, n, m);

        //go up
        go(x, y + 1, n, m);
    }
    
    public static void main(String[] args) {

        go(1, 1, 3, 3);
        System.out.println(count);
        
    }
}
