#include <stdio.h>
#include <conio.h>

int main(){
    
    int n = 5, sm, smi, temp;
    // int a[] = {7, 6, 3, 4, 1}; 
    int a[] = {33, 9, 47, 19, 1}; 


    for(int b=0; b<n; b++){
        sm = 100000;

        for(int i = b; i<n; i++){
            if(sm>a[i]){
                sm=a[i];
                smi = i;
            }
        }

        if(smi == b){
            continue;
        }

        temp = a[b];
        a[b] = sm;
        a[smi] = temp;

    }

    printf("Resultant array is \n");
    for(int i = 0; i<n; i++){
        printf("[%d] ", a[i]);
    }
    
    return 0;
}