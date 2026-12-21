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
    class Node {
        TreeNode root;
        int index;

        Node(TreeNode root, int index) {
            this.root = root;
            this.index = index;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int maxWidth = 1;
        Queue<Node> q = new LinkedList<>();

        q.offer(new Node(root, 0));

        while (!q.isEmpty()) {
            int size = q.size();
            Node prev = null;

            for (int i = 0; i < size; i++) {
                Node node = q.poll();

                if (prev == null) {
                    prev = node;
                } else {
                    maxWidth = Math.max(maxWidth, node.index - prev.index + 1);
                }

                if (node.root.left != null) {
                    q.offer(new Node(node.root.left, 2 * node.index + 1));
                }

                if (node.root.right != null) {
                    q.offer(new Node(node.root.right, 2 * node.index + 2));
                }
            }
        }

        return maxWidth;
    }
}