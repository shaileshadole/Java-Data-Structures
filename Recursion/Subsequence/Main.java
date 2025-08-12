public class Main {
    
    public static void solve(String name, int index, String newString){

        if(index >= name.length()){
            System.out.println(newString);
            return;
        }

        //Exclude
        solve(name, index+1, newString);

        char newChar = name.charAt(index);

        //Include
        solve(name, index+1, newString+newChar);

    }
    
    
    public static void main(String[] args) {
        System.out.println("Hello");

        String name = "abc";
        solve(name, 0, "");
    }

}    