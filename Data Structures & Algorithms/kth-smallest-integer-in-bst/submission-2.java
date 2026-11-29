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
 //Intuition - 

class Solution {
    int count = 0;
    public int kthSmallest(TreeNode root, int k) {

        int ans = -1;

        if(root != null)
        {
            ans = kthSmallest(root.left,k);
            if(ans != -1)
                return ans;
            count++;
            if(count == k)
                return root.val;
            ans = kthSmallest(root.right,k);
        }
        return ans;
        
    }
}
