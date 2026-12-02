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
    private HashSet<Integer> hash;
    private boolean f(TreeNode node,int k){
        if(node == null)return false;
        if(hash.contains(node.val))return true;
        hash.add(k - node.val);
        boolean left = f(node.left,k);
        boolean right = f(node.right,k);
        return left || right;
    }
    public boolean findTarget(TreeNode root, int k) {
        hash = new HashSet<>();
        return f(root,k);
    }
}