public class Main{
    
    public static int flag = 0;

    public static void move(char[] xxx, int index){
    
        //base Condition
        if(index == xxx.length - 1){
            return;
        }

        //Kaam
        if(xxx[index] == 'x'){
            
            while(xxx[xxx.length - flag - 1] == 'x'){
                flag++;
            }

            if(xxx.length - flag  == index){
                return;
            }

            xxx[index] = xxx[xxx.length - flag - 1];
            xxx[xxx.length - flag - 1] = 'x';
        }

        //recursion
        move(xxx, index+1);
    }
    
    
    
    public static void main(String[] args) {
        String str = "abxdxabxvd";
        char[] xxx = str.toCharArray();
        move(xxx, 0);

        String newString = new String(xxx);
        System.out.println(newString);
    }
}