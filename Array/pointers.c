#include<stdio.h>
#include<conio.h>

int main(){
    
    int a[5], i;
    int *q = a;

    printf("Enter the numbers");
    for(i = 0; i<5; i++){
        scanf("%d", &i[q]);
    }

    printf("\nYour Array is : ");
    for(i = 0; i < 5; i++){
        printf("%d ", *(q)+i);
    }



    
    
    return 0;
}