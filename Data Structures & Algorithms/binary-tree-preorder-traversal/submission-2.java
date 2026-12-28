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

    private List<Integer> result;
    private Deque<TreeNode> stack;

    public List<Integer> preorderTraversal(TreeNode root) {
        result = new ArrayList<>();
        stack = new ArrayDeque<>(); // Keeps track of unvisited nodes

        if (root == null) {
            return result;
        }

        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();

            TreeNode left = node.left;
            TreeNode right = node.right;

            if (right != null)
                stack.push(right);
            if (left != null)
                stack.push(left);

            result.add(node.val);
        }

        return result;

        // Use a stack and a list to keep track of traversal
    }
}