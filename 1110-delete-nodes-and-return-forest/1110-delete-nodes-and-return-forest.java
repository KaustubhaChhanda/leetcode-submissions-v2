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
    Set<Integer> set = new HashSet<>();
    List<TreeNode> list = new ArrayList<>();

    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        for (int val : to_delete) {
            set.add(val);
        }

        delete(root);

        if (!set.contains(root.val)) {
            list.add(root);
        }

        return list;
    }

    private TreeNode delete(TreeNode root) {
        if (root == null) {
            return null;
        }

        root.left = delete(root.left);
        root.right = delete(root.right);

        if (set.contains(root.val)) {
            if (root.left != null) {
                list.add(root.left);
            }

            if (root.right != null) {
                list.add(root.right);
            }

            return null;
        }

        return root;
    }
}