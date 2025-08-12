#include<stdio.h>
#include<conio.h>
#include<stdlib.h>

struct node {
    int data;
    struct node *next;
};


int main(){


    struct node *newNode, *prevNode, *currentNode, *nextNode, *head, *temp;
    int choice = 1, data=99, runs=1;
    int shai = 1;
    head = 0;
    temp=0;

    // while(choice != 0){
    //     newNode = (struct node*)malloc(sizeof(struct node));
    //     printf("\nEnter the Data : ");
    //     scanf("%d", &newNode -> data);
    //     newNode->next = 0;


    //     if(head == 0){
    //         temp = head = newNode;
    //     }else{
    //         temp->next = newNode;
    //         temp = newNode;
    //     }

    //     printf("Do you wish to continue(1, 0)? : ");
    //     scanf("%d", &choice);
    // }


    //Self making linked list
    while(shai != 6){
        newNode = (struct node*)malloc(sizeof(struct node));
        newNode->data = data;
        data--;
        newNode->next = 0;


        if(head == 0){
            temp = head = newNode;
        }else{
            temp->next = newNode;
            temp = newNode;
        }
        shai++;

    }


    //Showing the Linked List 
    printf("\n\nHere is the Linked List\n");
    temp=head;
    while(temp!=0){
        printf("[%d] ", temp->data);
        temp=temp->next;
    }

    //Reversing the Linked List
    prevNode = head;
    nextNode = head;
    currentNode = head;

    // currentNode->next=0;

    while(currentNode->next != 0){
        // if(currentNode = head){
        //     currentNode->next=0;
        // }else{
        //     currentNode->next=prevNode;
        // }
        // prevNode = currentNode;
        // currentNode = nextNode;
        // nextNode = nextNode->next;

        prevNode = currentNode;
        currentNode = nextNode;
        nextNode = nextNode->next;
        currentNode->next=prevNode;

        //runs
        printf("\nRuns %d times", runs);
        runs++;

        printf("\n\n%%%%%%%%%%%%%%%%%%%%");
        printf("\nHead : %p", head);
        printf("\nPrev Node : %p", prevNode);
        printf("\nCurrent Node : %p", currentNode);
        printf("\nNext Node : %p", nextNode);

    };
    printf("\nOut of Loop");

    head->next=0;
    head=prevNode;

    printf("\nHead : %p", head);
    printf("\nPrev Node : %p", prevNode);
    printf("\nCurrent Node : %p", currentNode);
    printf("\nNext Node : %p", nextNode);


  

    //Showing the Linked List 
    printf("\n\nHere is the Linked List After Reversal\n");
    temp=head;
    while(temp!=0){
        printf("[%d] ", temp->data);
        temp=temp->next;
    }

    return 0;

}