public class Kadane{
    public static void main(String[] args) {
        
        int[] array = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        int max = 3, sum = 0;
        int[] array2 = new int[array.length - max + 1];

        for(int i = 0; i < array2.length; i++){
            for(int j = 0; j < max; j++){
                sum += array[i + j];
            }
            array2[i] = sum;
            sum = 0;
        }

        //comparing each value of array2
        int big = -1, index = -1;
        for(int k = 0; k < array2.length; k++){
            if(array[k] > big){
                big = array[k];
                index = k;
            }
        }

        System.out.println("\n\nIndexes are from " + index + " to " + (index + max - 1));
        System.out.println("Here is max part array");
        for(int l = index; l < index + max; l++){
            System.out.print("[" + array[l] + "] ");
        }

    }


}