// public class Main{

//     public static int flag = 0;
    
//     public static boolean checkfun(int[] array, int index){
        
//         if(array[index - 1] >= array[index]){
//             flag = 1;
//         }

//         if(index != array.length){
//             checkfun(array, index+1);
//         }

//         return true;
//     }
    
//     public static void main(String[] args) {
//         int[] array = {1, 2, 4, 4, 5};
        
//         System.out.println(checkfun(array, 1));
//     }
// }


































public class Main{
    
    public static boolean checkfun(int[] array, int index){
        
        if(array[index - 1] >= array[index]){
            return false;
        }

        if(index != array.length-1){
            return checkfun(array, index+1);
        }

        return true;
    }
    
    public static void main(String[] args) {
        int[] array = {1, 2, 4, 5, 9};
        
        System.out.println(checkfun(array, 1));
    }
}




