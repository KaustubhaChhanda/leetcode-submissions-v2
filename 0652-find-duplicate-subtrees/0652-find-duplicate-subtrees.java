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
    Map<String, TreeNode> map;
    Set<TreeNode> set;

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        map = new HashMap<>();   
        set = new HashSet<>();

        dfs(root);

        List<TreeNode> list = new ArrayList<>();

        for (TreeNode node : set) {
            list.add(node);
        }

        return list;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }

        StringBuilder sb = new StringBuilder();
        format(root, sb);

        String s = sb.toString();

        if (map.containsKey(s)) {
            set.add(map.get(s));
        }

        map.putIfAbsent(s, root);

        dfs(root.left);
        dfs(root.right);
    }

    private void format(TreeNode root, StringBuilder sb) {
        if (root == null) {
            sb.append("#_");
            return;
        }

        sb.append(root.val);
        sb.append("_");

        sb.append("L_");
        format(root.left, sb);

        sb.append("R_");
        format(root.right, sb);
    }
}