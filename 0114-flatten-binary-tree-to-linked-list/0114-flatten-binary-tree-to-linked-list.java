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
    List<TreeNode> list = new ArrayList<>();

    public void flatten(TreeNode root) {
        getList(root);

        TreeNode dummy = new TreeNode(-1);
        TreeNode temp = dummy;

        for (TreeNode node : list) {
            temp.left = null;
            temp.right = node;
            temp = temp.right;
        }
    }

    private void getList(TreeNode root) {
        if (root == null) {
            return;
        }

        list.add(root);

        getList(root.left);
        getList(root.right);
    }
}