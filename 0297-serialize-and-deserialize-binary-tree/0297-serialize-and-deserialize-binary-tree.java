/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();

        dfs(root, sb);

        return sb.toString();
    }

    private void dfs(TreeNode root, StringBuilder sb) {
        if (root == null) {
            sb.append("null/");
            return;
        }

        sb.append(root.val + "/");

        dfs(root.left, sb);
        dfs(root.right, sb);
    }

    int index;

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        index = 0;
        data = data.substring(0, data.length() - 1);

        String[] nodes = data.split("/");

        return dfs(nodes);
    }

    private TreeNode dfs(String[] nodes) {
        if (nodes[index].equals("null")) {
            index++;
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(nodes[index]));

        index++;

        node.left = dfs(nodes);
        node.right = dfs(nodes);

        return node;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));