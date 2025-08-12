//Nokia Key problem

public class Main{

    public static String[] set = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public static void printComb(String str, int index, String newString){

        // System.out.println("Entered with  " + index);


        //Base condition
        if(index == str.length()){
            System.out.println(newString);
            return;
        }


        // System.out.println(str.charAt(index));
        // // System.out.println(set[]);
        // System.out.println(set[str.charAt(index) - '0']);

        // System.out.println(set[str.charAt(index) - '0'].length());

        //Kaam
        for(int i = 0; i < set[str.charAt(index) - '0'].length(); i++){
            // System.out.println(i);  
            printComb(str, index + 1, newString + set[str.charAt(index) - '0'].charAt(i));
        }
    }


    public static void main(String[] args) {
        
        String str = "23";
        printComb(str, 0, "");
    }
}