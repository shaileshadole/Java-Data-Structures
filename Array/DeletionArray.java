public class DeletionArray {

    public static void main(String[] args) {

        int array[] = {1, 2, 3, 4, 5, 6, 7};

        int pos = 5;
        int size = array.length;

        System.out.println("Here is your Array!");
        for(int i = 0; i<size; i++){
            System.out.print(" " + array[i]);
        }


        //Deleting desired Element
        for(int i = pos - 1; i < size -1; i++){
            array[i] = array[i+1];
        }
        array[size-1] = 0;


        //Creating New Array
        int[] newarray = new int[size-1];
        for(int i = 0; i<size-1; i++){
            newarray[i] = array[i];
        }


        System.out.println("\n\nHere is your new Array!");
        for(int i = 0; i<size-1; i++){
            System.out.print(" " + newarray[i]);
        }

    }
}