/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    Map<TreeNode, TreeNode> map = new HashMap<>();
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        if (k == 0) {
            return new ArrayList<>(Arrays.asList(target.val));
        }

        dfs(root);

        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> set = new HashSet<>();
        q.offer(target);
        set.add(target);

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();

                if (curr.left != null && !set.contains(curr.left)) {
                    q.offer(curr.left);
                    set.add(curr.left);
                }

                if (curr.right != null && !set.contains(curr.right)) {
                    q.offer(curr.right);
                    set.add(curr.right);
                }

                TreeNode parent = map.getOrDefault(curr, null);

                if (parent != null && !set.contains(parent)) {
                    q.offer(parent);
                    set.add(parent);
                }
            }

            k--;

            if (k == 0) {
                break;
            }
        }

        List<Integer> list = new ArrayList<>();

        while (!q.isEmpty()) {
            list.add(q.poll().val);
        }

        return list;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }

        if (root.left != null) {
            map.put(root.left, root);
        }

        if (root.right != null) {
            map.put(root.right, root);
        }

        dfs(root.left);
        dfs(root.right);
    }
}