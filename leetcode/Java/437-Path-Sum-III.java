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
    private Map<Long, Integer> prefix;
    private int count;

    public int pathSum(TreeNode root, int targetSum) {
        prefix = new HashMap<>();
        prefix.put(0L, 1);
        count = 0;

        dfs(root, 0L, targetSum);

        return count;
    }

    private void dfs(TreeNode node, long currentSum, int targetSum) {
        if (node == null) {
            return;
        }

        currentSum += node.val;

        count += prefix.getOrDefault(currentSum - targetSum, 0);

        prefix.put(currentSum, prefix.getOrDefault(currentSum, 0) + 1);

        dfs(node.left, currentSum, targetSum);
        dfs(node.right, currentSum, targetSum);

        prefix.put(currentSum, prefix.get(currentSum) - 1);
    }
}