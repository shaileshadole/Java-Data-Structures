#include <stdio.h>
#include <conio.h>

int main(){
    
    int arr[5] = {78, 23, 13, 2, 55};
    int length = 5;
    //Printing the Elements
    printf("Here is your Array\n");
    for(int i = 0; i<length; i++){
        printf("[%d] ", arr[i]);
    }

    // int i=0, j=1;
    // while(i<length){
    //     while(j<length){
    //         if(arr[i]>arr[j]){
    //             i=j;
    //         }
    //         j++;
    //     }
    //     if(j=length){
    //         break;
    //     }
    // }

    //Selection sort Logic
    int i=0, j=1, k=0;
    while(k<length){

        while(i<length){
            while(j<length){
                printf("\n i=%d j=%d k=%d", i, j, k);
                if(arr[i]>arr[j]){
                    printf("\n++++Eureka");
                    i=j;
                    break;
                }
                j++;

            }
        }
        arr[k]=arr[i];
        k++;
        i++;
        j=0;
    }

    //Printing the Elements
    printf("Here is your Array\n");
    for(int i = 0; i<length; i++){
        printf("[%d] ", arr[i]);
    }

    
    return 0;
}