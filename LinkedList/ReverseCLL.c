#include <stdio.h>
#include <stdlib.h>

// Defining a node of Linked List
struct node{
    int data;
    struct node *next;
};

//reversing the linked list
void reverseCLL(struct node** tail){
    // struct node *prev, *current, *next;

    // prev=(*tail)->next;
    // current=prev->next;
    // next=current->next;

    // (*tail)=(*tail)->next;

    // while(prev->next != (*tail)->next){
    //     current->next=prev;
    //     prev=current;
    //     current=next;
    //     next=next->next;
    // }

    // current->next=prev;

    if (*tail == NULL) return;

    struct node *prev, *current, *next, *head;
    head = (*tail)->next;

    prev = *tail;
    current = head;
    next = current->next;

    do {
        current->next = prev;
        prev = current;
        current = next;
        next = next->next;
    } while (current != head);

    head->next = prev;
    *tail = head;
}

// Creating a Circular Linked List
void createCLL(struct node** tail){
    int choice = 1;
    struct node* newnode;

    while(choice){
        newnode = (struct node*)malloc(sizeof(struct node));

        printf("Enter data: ");
        scanf("%d", &newnode->data);
        newnode->next = 0;

        if(*tail == 0){
            *tail = newnode;
            newnode->next = newnode;
        }else{
            newnode->next = (*tail)->next;
            (*tail)->next = newnode;
            *tail = newnode;
        }

        printf("1 to continue, 0 to exit: ");
        scanf("%d", &choice);
    }
}

// Displaying the Circular Linked List    
void displayCLL(struct node* tail){
    struct node* temp;
    printf("\n");
    if(tail == 0){
        printf("The list is empty!!!\n");
    }else{
        temp = tail->next;
        
        do {
            printf("[%d] ", temp->data);
            temp = temp->next;
        } while(temp != tail->next);
    }
}

int main(){
    struct node *tail = 0;
    
    createCLL(&tail);
    displayCLL(tail);

    reverseCLL(&tail);
    displayCLL(tail);
    
    return 0;
}
