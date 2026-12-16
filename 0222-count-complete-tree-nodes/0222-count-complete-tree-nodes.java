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
    public int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftHeight = getLeftHeight(root.left);
        int rightHeight = getRightHeight(root.right);

        if (leftHeight != rightHeight)   {
            return 1 + countNodes(root.left) + countNodes(root.right);
        }

        return 1 + ((int) Math.pow(2, leftHeight) - 1) + ((int) Math.pow(2, rightHeight) - 1);
    }

    private int getLeftHeight(TreeNode root) {
        if (root == null) {
            return 0;
        }

        return 1 + getLeftHeight(root.left);
    }

    private int getRightHeight(TreeNode root) {
        if (root == null) {
            return 0;
        }

        return 1 + getRightHeight(root.right);
    }
}