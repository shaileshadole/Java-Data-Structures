#include<stdio.h>
#include<conio.h>

int main(){

    int arr[5] = {1, 2, 3, 4, 5};
    int i=0, item;

    printf("Enter the Required Element : ");
    scanf("%d", &item);

    while(i<5){

        if(arr[i] == item){
            printf("Item found on location %d \n", i);
            break;
        }
        i++;
    } 

    if(i>=5){
        printf("Item not found!!! \n");
    }

    return 0;

}