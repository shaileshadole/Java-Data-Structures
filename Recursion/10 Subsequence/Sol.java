public class Sol {
    
    public static int call = 1;
    
    public static void subsequences(String str, int idx, String newString){

        System.out.println("Call : " + call++ + " with string " + newString + " and Index " + idx);
        if(idx == str.length()){
            System.out.println("\n**********");
            System.out.println(newString);
            System.out.println("**********\n");
            return;
        }
        char currChar = str.charAt(idx);

        //to be
        subsequences(str, idx+1, newString+currChar);

        //or not to be
        subsequences(str, idx+1, newString);
    }
    
    public static void main(String[] args) {
        String str = "abc";
        subsequences(str, 0, "");
    }
}
