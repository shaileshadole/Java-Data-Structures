//Merge Sort

public class Sol {
    public static void mergeSort(int[] array, int start, int end){
        //base condition
        if(start >= end){
            return;
        }

        int mid = (start + end)/2;
        mergeSort(array, start, mid);
        mergeSort(array, mid+1, end); 
        merge(array, start, mid, end);
    }

    public static void merge(int[] array, int start, int mid, int end){
        int[] temp = new int[end - start + 1];
        int i = start;
        int j = mid+1;
        int k = 0;

        //comparing elements
        while(i <= mid && j <= end){
            if(array[i] < array[j]){
                temp[k] = array[i];
                i++;
            }else{
                temp[k] = array[j];
                j++;
            }
            k++;
        }

        //first wala khatam zala t
        if(i > mid){
            while(j <= end){
                temp[k] = array[j];
                j++;
                k++;
            }
        }
        //second wala khatam zala t
        else{
            while(i <= mid){
                temp[k] = array[i];
                i++;
                k++;
            }
        }

        //populating the original array
        for(int z = 0; z < temp.length; z++){
            array[start + z] = temp[z];
        }
    }
    
    public static void main(String[] args) {

        int array[] = {15, 5, 24, 8, 1, 3, 16, 10, 20};

        System.out.println("Before Sorting ");
        for(int ch : array){
            System.out.print(ch + " ");
        }

        mergeSort(array, 0, array.length - 1);

        System.out.println("\n\nAfter Sorting ");
        for(int ch : array){
            System.out.print(ch + " ");
        }
    }
}
