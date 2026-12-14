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
    int max = 0;

    class Pair {
        int min;
        int max;

        Pair(int min, int max) {
            this.min = min;
            this.max = max;
        }
    }

    public int maxAncestorDiff(TreeNode root) {
        max = 0;
        dfs(root);
        return max;
    }

    private Pair dfs(TreeNode root) {
        if (root == null) {
            return null;
        }

        Pair left = dfs(root.left);
        Pair right = dfs(root.right);

        int min = root.val;
        int maxVal = root.val;

        if (left != null) {
            max = Math.max(max, Math.abs(root.val - left.min));
            max = Math.max(max, Math.abs(root.val - left.max));

            min = Math.min(min, left.min);
            maxVal = Math.max(maxVal, left.max);
        }

        if (right != null) {
            max = Math.max(max, Math.abs(root.val - right.min));
            max = Math.max(max, Math.abs(root.val - right.max));

            min = Math.min(min, right.min);
            maxVal = Math.max(maxVal, right.max);
        }

        return new Pair(min, maxVal);
    }
}