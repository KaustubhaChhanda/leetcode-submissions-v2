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
    int index;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        index = 0;
        
        return build(preorder, inorder, 0, inorder.length - 1);
    }

    private TreeNode build(int[] preorder, int[] inorder, int left, int right) {
        if (left > right) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[index++]);

        int i = left;

        while (i <= right && root.val != inorder[i]) {
            i++;
        }

        root.left = build(preorder, inorder, left, i - 1);
        root.right = build(preorder, inorder, i + 1, right);

        return root;
    }
}