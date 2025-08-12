//My Insertion sort

#include<stdio.h>
#include<conio.h>

int main(){
    
    int i, j, z, temp, n=5;
    int a[] = {23, 10, 1, 5, 2};

    for(i = 1; i<n; i++){

        for(j=0; j<i; j++){
            if(a[i] < a[j]){
                temp = a[i];
                for(z=i; z>j;z--){
                    a[z] = a[z-1];
                }
                a[j] = temp;
            }
        }
    }

    //Printing the sorted array
    printf("Sorted Array is \n");
    for(i=0; i<n; i++){
        printf("[%d] ", a[i]);
    }  
    return 0;
}