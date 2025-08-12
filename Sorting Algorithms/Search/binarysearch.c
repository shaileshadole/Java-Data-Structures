//binary search code

#include<stdio.h>
#include<conio.h>

int main(){
    
    int a[5] = {1, 2, 3, 4, 5};
    int item; 
    int i=0;
    int lr=0, up=4;


    printf("Enter Searching Item: ");
    scanf("%d", &item);


    while(lr<=up){

        int mid=(lr+up)/2;

        if(a[mid] == item ){
            printf("Item found at index: ", &mid);
            break;
        }

        else{
            if(item > a[mid]){
                lr=mid+1;
            }else{
                up=mid-1;
            }
        }
        i++;
    }

    if()





    
    return 0;
}
