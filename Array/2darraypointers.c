#include<stdio.h>
#include<conio.h>

int main(){
    
    int a[2][3] = {1, 2, 3, 4, 5, 6};
    int *pointer = &a[0][0];



    printf("%u \n", pointer); 
    printf("%u \n", a); 
    printf("%u \n", &a[0][0]); 
    printf("%u \n", &a); 
    printf("%u \n", *a); 
    printf("%u \n", a[0]); 
    return 0;
}