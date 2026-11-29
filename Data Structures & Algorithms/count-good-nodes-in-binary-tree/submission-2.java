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
//Intuition - do a pre-order traversal - if root's val - is greater than max then increment count and update max and do then same for left sub tree and right sub tree

class Solution {
    
    public int goodNodes(TreeNode root) {

        int mx = Integer.MIN_VALUE;

        return countGoodNodes(root, mx);
    }

    public int countGoodNodes(TreeNode root, int mx)
    {
        int count = 0;

        if(root == null)
            return count;

        if(root.val >= mx)
        {
            count++;
            mx = root.val;
        }
            count += countGoodNodes(root.left,mx) + countGoodNodes(root.right, mx);

        return count;
    }
}
