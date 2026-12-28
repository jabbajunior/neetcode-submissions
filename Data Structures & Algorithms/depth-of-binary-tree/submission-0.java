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

class Solution {
    public int maxDepth(TreeNode root) {
        // Given root of Binary tree, return its depth (the furthest you can go counting the root)

        if (root == null) 
            return 0;

        return depth(root);
    }

    private int depth(TreeNode node) {
        // Base case is we are at a leaf node
        if (node == null) {
            return 0;
        }

        return Math.max(1 + depth(node.left), 1 + depth(node.right));
    }
}
