#include <stdio.h>
#include <conio.h>

int main(){
    
    int length, arr[50];
    printf("Enter the length of Array : ");
    scanf("%d", &length);

    //Entering the Elements
    for(int i = 0; i<length; i++){
        printf("Enter element %d : ", i+1);
        scanf("%d", &arr[i]);
    }

    //Printing the Elements
    printf("Here is your Array\n");
    for(int i = 0; i<length; i++){
        printf("[%d] ", arr[i]);
    }

    //Bubble Sorting Algorithm
    int i=0, j=1, count=1, temp;
    while(i<length){
        while(j<length){

            if(arr[i]>arr[j]){
                // printf("i=%d j=%d\n", i, j);
                temp = arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
            i++;
            j++;
        }
        i=0,j=1,count++;
        if(count==length){
            break;
        }
    }

    //Printing the Elements
    printf("\n\nHere is your sorted Array\n");
    for(int i = 0; i<length; i++){
        printf("[%d] ", arr[i]);
    }

    
    return 0;
}