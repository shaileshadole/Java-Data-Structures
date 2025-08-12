//This is tile problem from video 3 of shraddha didi

public class Recursion3_3 {
    
    public static int placeTiles(int n, int m){
        //base case
        if(n == m){
            return 2;
        }
        if(m > n){
            return 1;
        }

        //horizontally placed
        int horPlacement = placeTiles(n - 1, m);

        //vertically placed 
        int verPlacement = placeTiles(n - m, m);

        return horPlacement + verPlacement;
    }
    
    public static void main(String []args){

        int n = 4, m = 2;
        System.out.println(placeTiles(n, m));
    }
}
