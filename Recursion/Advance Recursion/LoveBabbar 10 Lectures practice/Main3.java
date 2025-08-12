//check if array is sorted

public class Main3{
    
    public static void sorted(int[] array, int index){

        System.out.println(index);

        //base condition
        if(array[index] > array[index + 1] ){
            System.out.println("Array is not sorted");
            return;
        }

        if(index > array.length - 3){
            System.out.println("Array is sorted");
            return;
        }

        //recursion
        sorted(array, index + 1);
    }
    
    public static void main(String[] args) {
        
        int[] array = {3, 16, 7, 8, 9};

        sorted(array, 0);
    }
}