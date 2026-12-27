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
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }

        root.left = deleteNode(root.left, key);
        root.right = deleteNode(root.right, key);

        if (root.val == key) {
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {
                attach(root.left, root.right);
            }

            return root.left;
        }

        return root;
    }

    private void attach(TreeNode first, TreeNode second) {
        if (first.right == null) {
            first.right = second;
            return;
        }

        attach(first.right, second);
    }
}