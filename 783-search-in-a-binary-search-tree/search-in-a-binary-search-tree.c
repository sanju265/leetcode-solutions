/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     struct TreeNode *left;
 *     struct TreeNode *right;
 * };
 */
struct TreeNode* searchBST(struct TreeNode* root, int val) {
        if(root == NULL) return NULL;
        if(root->val == val) return root;
        if (val<root->val) {
            root->left = searchBST(root->left,val);
            return searchBST(root->left,val);
        }
        else{
            root->right = searchBST(root->right,val);
            return searchBST(root->right,val);
        }
}