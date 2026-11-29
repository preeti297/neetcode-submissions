/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

 //intuition- since LCA should be found in a BST if p and q values are less than root, then ancestor would be available in the root left side and if p and q values are greater than root search in its right side of the tree, if not return root 

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        if(p.val < root. val && q.val < root.val)
            {
                return lowestCommonAncestor(root.left, p, q);
            }
        else if(p.val > root. val && q.val > root.val)
            {
                return lowestCommonAncestor(root.right, p, q);
            }
        return root;
        
    }
}
