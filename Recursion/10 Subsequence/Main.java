public class Main{
    public static void main(String[] args) {
        
        char[] x = {'a', '_', 'b', '_', 'c', '_'};

        for(int i=0; i<2; i++){
            for(int j=2; j<4; j++){
                for(int k=4; k<6; k++){
                    System.out.print(x[i]);
                    System.out.print(x[j]);
                    System.out.print(x[k] + "\n");
                }
            }
        }
    }
}