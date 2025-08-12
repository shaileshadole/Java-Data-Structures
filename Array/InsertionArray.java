import java.util.Scanner;

public class InsertionArray {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        int size=-1, element, position=-1;

        int[] array = new int[50];

        while(size<=0 || size>50){

            System.out.print("Enter the size of Array : ");
            size = sc.nextInt();

            if(size<=0){
                System.out.println("Please increase the size!!");
            }

            if(size>50){
                System.out.println("Please enter value less than 50");
            }
        }


        System.out.print("Enter the elements in Your Array : ");
        for(int i=0; i<size; i++){
            array[i] = sc.nextInt();
        }

        System.out.print("\nHere are your Elements : ");
        for(int i=0; i<size; i++){
            System.out.print(" " + array[i]);
        }



        System.out.print("\nEnter the element you want to insert : ");
        element = sc.nextInt();
        
        
        while(position<1 || position>size+1){

            System.out.print("\nEnter position where you want to insert : ");
            position = sc.nextInt();

            if(position<1){
                System.out.print("Enter a positive position : ");
            }

            if(position>size+1){
                System.out.println("Enter position less than the size(" + size+1 + ")");
            }
        }


        // Shift elements to the right to make space for insertion
        for (int i= size-1; i>=position - 1; i--){
            array[i+1] = array[i];
        }
        
        array[position-1] = element;
        // size++;


        System.out.print("\nHere is your new Array : ");
        for(int i=0; i<size+1; i++){
            System.out.print(" " + array[i]);
        }

        System.out.println(); // Print a new line for better formatting

        // Close the scanner to release resources
        sc.close();


    }
}
