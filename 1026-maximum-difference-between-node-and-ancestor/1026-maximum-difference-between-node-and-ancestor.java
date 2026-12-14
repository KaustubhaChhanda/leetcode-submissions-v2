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
        dfs(root);
        return max;
    }

    private Pair dfs(TreeNode root) {
        if (root.left == null && root.right == null) {
            return new Pair(root.val, root.val);
        }

        Pair left = new Pair(root.val, root.val);

        if (root.left != null) {
            left = dfs(root.left);
        }

        Pair right = new Pair(root.val, root.val);

        if (root.right != null) {
            right = dfs(root.right);
        }

        max = Math.max(max, Math.abs(root.val - left.min));
        max = Math.max(max, Math.abs(root.val - right.min));

        max = Math.max(max, Math.abs(root.val - left.max));
        max = Math.max(max, Math.abs(root.val - right.max));

        Pair curr = new Pair(
            Math.min(left.min, right.min),
            Math.max(left.max, right.max)
        );

        curr.min = Math.min(curr.min, root.val);
        curr.max = Math.max(curr.max, root.val);

        return curr;
    }
}