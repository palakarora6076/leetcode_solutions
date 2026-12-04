/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
private:
    void traverse(TreeNode* root, vector<int> &r){
        if (root==nullptr) return;
        r.push_back(root->val);
        traverse(root->left,r);
        traverse(root->right,r);
    }
public:
    vector<int> preorderTraversal(TreeNode* root) {
        vector<int> result;
        traverse(root,result);
        return result;
    }
};
