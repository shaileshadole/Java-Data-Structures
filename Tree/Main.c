#include <stdio.h>
#include <stdlib.h>
#include <conio.h>

struct node {
    int data;
    struct node *left, *right;
};

void preorder(struct node* root){

    if(root == 0){
        return;
    }

    printf("\n%d", root->data);
    preorder(root->left);
    preorder(root->right);
}

void inorder(struct node* root){
    if(root == 0){
        return;
    }

    inorder(root -> left);
    printf("\n%d", root->data);
    inorder(root -> right);
}

void postorder(struct node* root){

    if(root == 0){
        return;
    }

    postorder(root->left);
    postorder(root->right);
    printf("\n%d", root->data);
}

struct node* create(){

    int x;
    struct node *newnode;

    newnode = (struct node*) malloc(sizeof(struct node));

    printf("\nEnter data (-1 for no node): ");
    scanf("%d", &x);

    if(x == -1){
        return 0;
    }

    newnode -> data = x;
    printf("Enter left child of %d", x);

    newnode->left  = create();
    printf("Enter right child of %d", x);
    newnode->right = create();
    return newnode;
}



void main(){
    
    struct node* root;
    root = create();

    printf("\n\n*****This is Inorder");
    inorder(root);
    printf("\n\n*****This is Preorder");
    preorder(root);
    printf("\n\n*****This is Postorder");
    postorder(root);


    return;
}