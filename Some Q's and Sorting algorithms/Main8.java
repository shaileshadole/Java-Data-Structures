//Outputing the sum start and end at each point

public class Main8 {
    public static void main(String[] args) {
        
        // int[] array = {1, 2, 3, 4, 5};
        int[] array = {3, -4, 5, 4, -1, 7, -8};
        int n = array.length;

        System.out.println("Start End   Sum");
        for(int s = 0; s < n; s++){
            int currSum = 0;
            for(int e = s; e < n; e++){
                currSum += array[e];
                System.out.println(s + "     " + e + "      " + currSum);
            }
            System.out.println();
        }
    }
}
