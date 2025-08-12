public class Main{
    
    public static String kar(char[] array){

        int j = 0;

        for(int i = 0; i< array.length; i++){

            //Setting j to space index
            while(array[j] != ' '){
                j++;

                if(j==array.length){
                    break;
                }
            }

            char temp;
            //length by 2
            int lb2 = (j - i)/2;
            int start = i;
            int end = j-1;

            //swaping the letters of words
            while(lb2 != 0){
                temp = array[start];
                array[start] = array[end];
                array[end] = temp;
                start++;
                end--;
                lb2--;
            }

            i=j;
            //i le j chya equal kela because 

            j=j+1;
            //next character
        }

        return new String(array);
    }
    
    public static void main(String[] args) {
        
        String name = "My name is Raju";

        System.out.println(name);
        char[] array = name.toCharArray();
        System.out.println(kar(array));
    }
}