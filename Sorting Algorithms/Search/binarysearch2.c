#include<stdio.h>
#include<conio.h>

int main(){
    
    int a[11] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
    int item = 1;


    int i=0, lr=0, up=10, mid;

    while(lr<=up){

        mid = (lr+up)/2;

        printf("I=%d, lr=%d, up=%d, mid=%d\n\n", i, lr, up, mid);

        

        if(item==a[mid]){
            printf("Item found at position %d", mid);
            return 0;
        }else if(item>a[mid]){
            lr=mid+1;
        }else {
            up=mid-1;
        }

        i++;
        // printf("***********\n");


    }


    if(i==11){
        printf("Item not found!!!");
    }    
    return 0;
}