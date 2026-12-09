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
    private int sum = 0;

    public int sumNumbers(TreeNode root) {
        dfs(root, new ArrayList<>());

        return sum;
    }

    public void dfs(TreeNode node, ArrayList<Integer> path) {
        if (node == null) return;

        path.add(node.val);

        dfs(node.left, path);
        dfs(node.right, path);

        // Do stuff on node if leaf
        if (node.left == null && node.right == null) {
            //System.out.println(node.val + " " + path);
            int ten = 1;
            for (int i = path.size() - 1; i >= 0; i--) {
                sum += ten * path.get(i);
                ten *= 10;
            }
        }

        path.removeLast();
    }
}