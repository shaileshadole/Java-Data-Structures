//print all permutation of string "abc"

public class Main2 {
    
    static void permutation(String str, int index, String newString){

        //base condition
        if(index == str.length()){
            System.out.println(newString);
            return;
        }

        //kaam
        for(int i = 0; i<str.length(); i++){

            if(newString.indexOf(str.charAt(i)) == -1){
                permutation(str, index + 1, newString + str.charAt(i));
            }

        }
    }
    
    
    public static void main(String[] args){
        
        String str = "abc";

        permutation(str, 0, "");
    }
}
