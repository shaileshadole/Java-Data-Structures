#include<stdio.h>
#include<conio.h>
#include<stdlib.h>


struct node {
    int data;
    struct node *next;
};


void show(struct node* head){
    struct node* temp = head;
    printf("\nHere is your Linked list\n");

    while(temp != 0){
        printf("[%d] ", temp->data);
        temp = temp -> next;
    }
}



int main(){
    
    struct node *newNode ,*Navin, *temp, *head; 
    head = 0;
    temp = 0;
    int choice= 1;
    int count = 1;

    while(choice != 0){

        newNode = (struct node*)malloc(sizeof(struct node));
        printf("Enter the Data : ");
        scanf("%d", &newNode -> data);
        newNode -> next = 0;

        if(head == 0){
            head = temp = newNode;
        }else{
            temp -> next = newNode;
            temp = newNode;
        }

        printf("Do You Want to Continue(0, 1)?");
        scanf("%d", &choice);    
    }

    printf("\n\n&&&&&&&&&&&&&&&&&&&");
    printf("\nYou have successfully created the linked list!!!");
    show(head);
    


    //Inserting element
    int pos;
    printf("\nEnter the position : ");
    scanf("%d", &pos);    

    Navin = (struct node*)malloc(sizeof(struct node));
    printf("Enter The Data : ");
    scanf("%d", &Navin -> data);
    Navin -> next = 0;

    temp=head;
    if(pos == 1) {
        Navin -> next = head;
        head = Navin;
    }else{
        while(count < pos - 1 && temp != 0){
            temp = temp -> next;
            count++;
        }
        Navin -> next = temp -> next;
        temp -> next = Navin;
    }


    printf("\nElement inserted Successfully");
    show(head);
   
    return 0;

}