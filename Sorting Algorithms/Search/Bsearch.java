//Binary Search in java

import java.util.Scanner;

public class Bsearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int array[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11}; 

        System.out.println("Enter the target Element ");
        int target = sc.nextInt();

        sc.close();


        int lr=0, up=array.length - 1, mid;

        while(lr<=up){
            mid=(lr+up)/2;

            if(target == array[mid]){
                System.out.println("Item found at index " + mid);
                return;
            }
            else if(target>array[mid]){
                lr=mid+1;
            }else{
                up=mid-1;
            }
        }

            System.out.println("Item not found!");
    }
}
