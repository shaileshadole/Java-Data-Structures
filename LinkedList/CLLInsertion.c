#include <stdio.h>
#include <stdlib.h>

//Defining a node of Linked List
struct node{
    int data;
    struct node *next;
};


//Getting the required Length
int getlength(struct node* temp, struct node* tail){
    int count = 0;
    temp = tail -> next;

    while(temp != tail){
        temp = temp -> next;
        count++;
    }

    return count;
}


//Inserting a new node
void insertion(struct node* tail){
    int pos, i=1, l;
    struct node *navin, *temp;

    navin = (struct node*)malloc(sizeof(struct node));
    printf("\nEnter data to be inserted : ");
    scanf("%d", &navin->data);
    navin->next=0;

    printf("Enter Pos : ");
    scanf("%d", &pos);

    l = getlength(temp, tail);

    //If conditions 
    if(pos<0||pos>l){
        printf("Invalid Position");
    }else if(pos==1){
        insertatBeg(tail, navin);
    }else if(pos==l){
        insertatEnd(tail, navin);
    }else{
        insertatPos(tail, navin, temp, i, pos);
    }

}


//Inserting at the Beginning
void insertatBeg(struct node* tail, struct node* navin){
    if(tail == 0){
        tail = navin;
        tail->next=navin;
    }else{
        navin->next=tail->next;
        tail->next=navin;
    }
}


//Inserting at the End
void insertatEnd(struct node* tail, struct node* navin){
    if(tail==0){
        tail=navin;
        tail->next=navin;
    }else{
        navin->next=tail->next;
        tail->next=navin;
        tail=navin;
    }
}


//Inserting at required position
void insertatPos(struct node* tail, struct node* navin, struct node* temp, int i, int pos){
    temp = tail->next;
    
    while(i<pos-1){
        temp=temp->next;
        i++;
    }

    navin->next=temp->next;
    temp->next=navin;
}


//Creating a Circular Linked List
void createCLL(struct node** tail){
        int choice=1;
        struct node* newnode;

        while(choice){
            newnode = (struct node*)malloc(sizeof(struct node));

            printf("Enter data : ");
            scanf("%d", &newnode->data);
            newnode->next=0;

            if(*tail==0){
                *tail=newnode;
                newnode->next = newnode;
            }else{
                newnode->next = (*tail)->next;
                (*tail)->next = newnode;
                *tail = newnode;
            }

            printf("1 for continue, 0 for exit : ");
            scanf("%d", &choice);
        }
};
    

//Displaying the Circular Linked List    
void displayCLL(struct node* tail){
        struct node* temp;
        printf("\n");
        if(tail==0){
            printf("The list is empty!!!");
        }else{
            temp=tail->next;
            
            while(temp->next != tail->next){
                printf("[%d] ", temp->data);
                temp=temp->next;
            }
            printf("[%d]", temp->data);
        }
};


int main(){

    struct node *tail = 0;

    
    createCLL(&tail);
    displayCLL(tail);
    insertion(tail);
    displayCLL(tail);
    
    
    return 0;
}

