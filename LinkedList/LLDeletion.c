#include<stdio.h>
#include<stdlib.h>
#include<conio.h>

int main(){
    
    struct node {
        int data;
        struct node *next;
    };    

    struct node *newnode, *temp, *head;
    temp = 0;
    head = 0;
    int choice = 1;

    while(choice != 0){

        newnode = (struct node*)malloc(sizeof(struct node));
        printf("Enter data : ");
        scanf("%d", &newnode -> data);
        newnode->next = 0;

        if(head==0){
            head = temp = newnode;
        }else {
            temp->next = newnode;
            temp = newnode;
        }

        printf("Do you wish to Continue?(0, 1) : ");
        scanf("%d", &choice);

    }  
    

    // showing the linked list
    temp = head;
    printf("\n\nHere is your Linked List\n");
    while(temp!=0){
        printf("[%d]", temp->data);
        temp = temp->next;
    }




    //Deleting from specific position
    int pos, count = 1;
    printf("\nEnter the position : ");
    scanf("%d", &pos);
    struct node* prevNode = head;
    temp = head;

    if(pos==1){
        head = head -> next;
    }else{
        // while(count < pos - 1 && temp != 0){
            while(count < pos && temp != NULL){
            prevNode = temp;
            temp = temp -> next;
            count++;
        }
        if(temp == NULL){
            printf("\nInvalid Position");
        }else{
            prevNode -> next = temp -> next;
        }
    }
    printf("\nDeleted Successfully!");



    // showing the linked list
    temp = head;
    printf("\n\nHere is your Linked List\n");
    while(temp!=0){
        printf("[%d]", temp->data);
        temp = temp->next;
    }
    
    return 0;
}