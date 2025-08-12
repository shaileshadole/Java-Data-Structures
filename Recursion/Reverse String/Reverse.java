public class Reverse{
    
    public static void rev(int index, String x){

        if(index == -1){
            return;
        }

        System.out.println(x.charAt(index));

        rev(index - 1, x);
    }
    
    
    public static void main(String[] args) {
        System.out.println("Hello");

        rev(3, "abcd");
    }
}