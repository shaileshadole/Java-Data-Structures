#include<stdio.h>
#include<conio.h>
#include<stdlib.h>

struct node{
    int data;
    struct node *prev;
    struct node *next;
};

int main(){
    
    struct node *newnode, *head, *tail, *temp;
    int choice = 1, shai=0, nand=99;
    head = 0;


    while(choice != 0){
        newnode = (struct node*)malloc(sizeof(struct node));
        
        newnode->data=nand;
        printf("\nEnter Data : %d", nand);
        // printf("\nEnter Data : ");
        // scanf("%d", &newnode->data);

        if(head == 0){
            head = newnode;
            temp = head;
            temp -> prev =0;
            temp -> next = 0;
            tail = head;
        }else{
            temp -> next = newnode;
            temp -> next -> prev = temp;
            temp -> next -> next = 0;
            temp = temp -> next;
            tail = temp;
        }

        // printf("Do you wish to continue(0, 1)?");
        // scanf("%d", &choice);

        shai++;
        nand--;
        if(shai==5){
            break;

        }
    }

    //Printing the Doubly Linked List
    printf("\nHere is your Linked List\n");
    temp=head;
    while(temp!=0){

        printf("\n\nPrevious Address: %p", temp->prev);
        printf("\n Data            : [%d] ", temp->data);
        printf("\n Next Address    : %p", temp->next);
        temp=temp->next;
    }


    //Reversing the Linked List
    printf("\n\n\nReversing Starts");
    struct node *ptr1, *ptr2, *tempo;

    ptr1=head;
    ptr2=ptr1->next;

    printf("\nPtr1 and ptr2 set");
    while(nand<98){
        tempo=ptr1->next;
        ptr1->next=ptr1->prev;
        ptr1->prev=tempo;

        ptr1=ptr2;
        ptr2=ptr2->next;
        printf("\nLoop");

        nand++;

    }

    tempo=head;
    head=tail;
    tail=tempo;
    printf("\nOut of Loop");

    //Printing the Doubly Linked List
    printf("\n\nHere is your Linked List after Reversal\n");
    temp=head;
    while(temp!=0){

        printf("\n\nPrevious Address: %p", temp->prev);
        printf("\n Data            : [%d] ", temp->data);
        printf("\n Next Address    : %p", temp->next);
        temp=temp->prev;
    }


    return 0;
}