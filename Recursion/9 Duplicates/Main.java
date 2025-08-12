public class Main{

    public static int flag = -1;

    public static void duplicate(String str, int idx, String newString){

        //base Condition
        if(idx == str.length()){
            System.out.println(newString);
            return;
        }

        //Kaam
        flag=0;
        for(int i = 0; i < newString.length(); i++){
            if(str.charAt(idx) == newString.charAt(i)){
                flag=1;
            }
        }

        if(flag==0){
            newString += str.charAt(idx);
        }

        //recursion
        duplicate(str, idx+1, newString);
    }
    



    public static void main(String[] args) {
        // String str = "lssldsd";
        String str = "abbccda";
        duplicate(str, 0, "");
    }
}