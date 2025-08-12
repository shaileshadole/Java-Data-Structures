//789 -> Seven eight nine

public class Main2 {

    public static String[] map = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
    
    public static void say(String str, int index){
        
        //base condition
        if(index == str.length()){
            return;
        }

        System.out.println(map[str.charAt(index) - '0']);

        say(str, index+1);
    }
    
    public static void main(String[] args) {
        
        int number = 385973879;
        String str = String.valueOf(number);

        say(str, 0);
    }
}
