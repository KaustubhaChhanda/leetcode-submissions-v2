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
    int paths = 0;

    public int pathSum(TreeNode root, int targetSum) {
        dfs(root, (long) targetSum, false);

        return paths;    
    }

    private void dfs(TreeNode root, long targetSum, boolean started) {
        if (root == null) {
            return;
        }

        long newSum = targetSum - root.val;

        if (newSum == 0) {
            paths++;
        }

        if (started) {
            dfs(root.left, newSum, started);
            dfs(root.right, newSum, started);
        } else {
            dfs(root.left, targetSum, started);
            dfs(root.right, targetSum, started);

            dfs(root.left, newSum, true);
            dfs(root.right, newSum, true);
        }
    }
}