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
    Map<String, Integer> map;
    List<TreeNode> list;

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        map = new HashMap<>();
        list = new ArrayList<>();

        solve(root);

        return list;    
    }

    private String solve(TreeNode root) {
        if (root == null) {
            return "_";
        }

        String s = root.val + "," + solve(root.left) + "," + solve(root.right);

        if (map.containsKey(s) && map.get(s) == 1) {
            list.add(root);
        }

        map.put(s, map.getOrDefault(s, 0) + 1);

        return s;
    }
}