/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     struct TreeNode *left;
 *     struct TreeNode *right;
 * };
 */
struct TreeNode* searchBST(struct TreeNode* root, int val) 
{
    struct TreeNode *Ans = NULL;

    while(root!=NULL)
    {
        if(root->val ==val)
        {
            Ans = root;
            break;
        }
        else if(val<root->val)
        {
            root = root->left;
        }
        else
        {
            root = root->right;
        }
    }    

    return Ans;
}
