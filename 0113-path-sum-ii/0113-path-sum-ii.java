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
    List<List<Integer>> res;
    void dfs(TreeNode root, int target, List<Integer> path) {
        if(root == null) return;
        path.add(root.val);
        if(root.left == null && root.right == null && target == root.val) {
                res.add(new ArrayList<>(path));
        } else {
            dfs(root.left, target-root.val, path);
            dfs(root.right, target-root.val, path);
        }
        path.remove(path.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        res = new ArrayList<>();
        dfs(root, targetSum, new ArrayList<>());
        return res;
    }
}