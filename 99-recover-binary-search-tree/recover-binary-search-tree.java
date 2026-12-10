/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *  333       this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    boolean flag = false;
    TreeNode first = null;
    TreeNode sus = null;
    TreeNode prev = null;
    private void swap(TreeNode node1,TreeNode node2){
        int temp = node1.val;
        node1.val = node2.val;
        node2.val = temp;
    }
    private void recover(TreeNode node){
        if(flag)return;
        if(node == null)return;
        recover(node.left);
        if(prev != null && node.val < prev.val){
            if(first != null){
                swap(node,first);
                flag = true;
                return;
            }else{ 
                //System.out.println("came here");
                first = prev;
                sus = node;
            }
        }
        prev = node;
        recover(node.right);
    }
    public void recoverTree(TreeNode root) {
        recover(root);
        if(!flag){
            swap(first,sus);
        }
    }
}