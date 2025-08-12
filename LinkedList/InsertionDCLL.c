#include <stdio.h>
#include <stdlib.h>

struct node {
    int data;
    struct node *prev;
    struct node *next;
};

void insertatBeg(struct node **head, struct node *tail){
    struct node *newnode = (struct node *)malloc(sizeof(struct node));

    newnode -> next = (*head);
    newnode -> prev = tail;
    (*head) -> prev = newnode;
    (*head) = newnode;
}

void insertatEnd(struct node *head, struct node **tail){
    struct node *newnode = (struct node *)malloc(sizeof(struct node));

    newnode -> next = head;
    newnode -> prev = (*tail);
    (*tail) -> next = newnode;
    (*tail) = newnode;
}

void insertatPos(){
    struct node *temp, *newnode;
    newnode = (struct node *)malloc(sizeof(struct node));

    newnode -> prev = temp;
    newnode -> next = temp -> next;
    temp -> next -> prev = newnode;
    temp -> next = newnode;

}

void insertion(struct node **head, struct node **tail){
    int pos, l=0;
    printf("Enter Position : ");
    scanf("%d", &pos);

    if(pos==1){
        insertatBeg(head, *tail);
    }else if(pos==l){
        insertatEnd(*head, tail);
    }else{
        insertatPos();
    }
}


int main(){
    struct node *newnode, *tail=NULL, *temp=NULL, *head=NULL;
    int choice = 1;

    while(choice != 0){
        newnode = (struct node*)malloc(sizeof(struct node));
        printf("Enter the data : ");
        scanf("%d", &newnode->data);



        if(head==NULL){
            head=newnode;
            tail=newnode;
            newnode->prev=newnode;
            newnode->next=newnode;
            temp=newnode;
        }else{
            tail=newnode;
            head->prev=tail;
            tail->next=head;
            newnode->prev=temp;
            temp->next=newnode;

            temp=newnode;
        }

        printf("Do you wish to continue : ");
        scanf("%d", &choice);
    };

    // display(struct node *tail);
    // struct node *temp;

    //Displaying all nodes
    temp=head;
    if(temp==0){
        printf("The list is Empty");
        // return;
    }

    while(temp!=tail){
        printf("[%d] ", temp->data);
        temp=temp->next;
    }
    printf("[%d] ", temp->data);

    //Insertion function
    insertion(&head, &tail);


    //Displaying all nodes
    temp=head;
    if(temp==0){
        printf("The list is Empty");
        // return;
    }

    while(temp!=tail){
        printf("[%d] ", temp->data);
        temp=temp->next;
    }
    printf("[%d] ", temp->data);
}