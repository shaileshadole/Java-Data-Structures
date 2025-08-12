// public class Main{
    
//     public static void permutation(String str, int index, String newStr){

//         //base condition
//         if(index == str.length()){
//             System.out.println(newStr);
//             return;
//         }


//         for(int i = 0; i < str.length(); i++){

//             if(newStr.indexOf(str.charAt(i)) == -1){
//                 permutation(str, index + 1, newStr + str.charAt(i));
//             }
//         }
//     }
    
//     public static void main(String[] args) {
        
//         String str = "ABC";
//         permutation(str, 0, "");

//     }
// }

































public class Main{
    
    public static void printPermutation(String str, String perm){
        if(str.length() == 0){
            System.out.println(perm);
            return;
        }


        for(int i = 0; i < str.length(); i++){
            char currChar = str.charAt(i);
            String newStr = str.substring(0, i) + str.substring(i+1);
            System.out.println("For i = " + i + " String = " + str +" currChar = " + currChar + " newStr = " + newStr);
            printPermutation(newStr, perm + currChar);

        }
    }
    
    
    public static void main(String[] args) {
        
        String str = "ABC";

        printPermutation(str, "");
    }
}