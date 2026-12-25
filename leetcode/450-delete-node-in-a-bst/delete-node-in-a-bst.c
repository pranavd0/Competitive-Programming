/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     struct TreeNode *left;
 *     struct TreeNode *right;
 * };
 */
struct TreeNode* deleteNode(struct TreeNode* root, int key) 
{
    // 3 Cases:
    //  1. Node Not present 
    //  2. Node to be Deleted has atmost to child: in such case connect parent with child 
    //  3. Node to be Deleted has 2 child : replace the current node with inorder successor and delete successor 
    if(root == NULL)
    {
        return NULL;
    }

    struct TreeNode *temp = root;
    struct TreeNode *parent = NULL;
    struct TreeNode *toDel = NULL;

    while(temp!=NULL)
    {
        if(key == temp->val)
        {
            toDel = temp;
            break;
        }
        else if(key < temp->val)
        {
            parent = temp;
            temp = temp->left;
        }
        else
        {
            parent = temp;
            temp = temp->right;
        }
    }

    if(toDel==NULL)         //Node not Found
    {
        return root;
    }

    if(toDel->left == NULL || toDel->right == NULL)         //Atmost 1 Child
    {
        struct TreeNode *child = NULL;

        //Finding Child of toDel
        if(toDel->left == NULL && toDel->right == NULL)
        {
            child = NULL;
        }
        else if(toDel->left == NULL)
        {
            child = toDel->right;
        }
        else
        {
            child = toDel->left;
        }

        //checking whther toDel was on leftside of parent or right 
        //and connecting the links accordingly
        if(parent == NULL)          //parent = null mentions that node to be deleted is root 
        {
            parent = child;
            root = parent;
        }
        else if(parent->left == toDel)
        {
            parent->left = child;
        }
        else
        {
            parent->right = child;
        }

        free(toDel);
    }
    else            //2 Child
    {
        //to find inorder Successor:
        //inorder successor smallest greater element than the node
        //thats why first right move is imp
        temp = toDel->right;
        struct TreeNode *prev = NULL;

        //always left node will give smallest node
        while(temp->left != NULL)
        {
            prev = temp;
            temp = temp->left;
        }

        toDel->val = temp->val;

        if(prev == NULL)        // changing parent when successor is immidiate child node i.e node to be deleted is root node
        //in such case we will make parent as the node to be deleted (i.e) root node and continue our process
        //prev == NULL shows that node to be deleted is root
        {
            prev = toDel;
        }
        //connecting links properly to the parent
        if(prev->right == temp)
        {
            prev->right = temp->right;
        }
        else
        {
            prev->left = temp->right;
        }
        
        free(temp);
    }

    return root;
}
