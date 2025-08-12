//Tile Problem

public class Main4 {
    
    public static void tile(int x, int target, int m, int tile){

        if(x == target){
            System.out.println(tile);
            return;
        }else if(x > target){
            return;
        }


        //kaam
        tile(x + 1, target, m, tile + 1);
        tile(x + m, target, m, tile + (target/m));
    }


    public static void main(String[] args) {
        
        int n = 5, m = 3;
        tile(0, n, m, 0);
    }
}
