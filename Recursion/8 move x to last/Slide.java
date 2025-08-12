public class Slide {
    
    public static int flag = -1;
    
    public static void slide(char[] xxx, int index){

        //Base Condition
        if(index == xxx.length - 1){
            return;
        }

        //Kaam
        flag=index+1;
        if(xxx[index] == 'x'){
            while(xxx[flag] == 'x'){
                if(flag == xxx.length-1){
                    return;
                }
                flag++;
            }

            xxx[index] = xxx[flag];
            xxx[flag] = 'x';
        }


        //Recursion
        slide(xxx, index+1);
    }
    
    
    public static void main(String[] args) {
        String str = "abxdhxdxxh";
        // String str = "xbxcx";
        char[] xxx = str.toCharArray();

        slide(xxx, 0);
        String newString = new String(xxx);
        System.out.println(newString);
    }
}
