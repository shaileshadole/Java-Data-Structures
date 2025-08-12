public class Recursion{
    
    public static int flag = 0, first = 0, last = 0;

    public static void find(String x, int index, char ch){
        if(index == x.length()){
            System.out.println( "First Occurance : " +first);
            System.out.println( "Last Occurance : " +last);
            return;
        }

        if(x.charAt(index) == ch){
            flag++;
            last = index;
        }

        if(flag == 1){
            first = index;
        }

        find(x, index+1, ch);
    }
    
    
    
    public static void main(String[] args) {
        String str = "abbaacdaefaah";
        find(str, 0, 'b');
    }
}