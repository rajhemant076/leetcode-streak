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
    static class info{
        int d;
        int h;
        info(int d,int h){
            this.h=h;
            this.d=d;

        }
    }
    public int diameterOfBinaryTree(TreeNode root) {
        return helper(root).d;
    }
    public info helper(TreeNode root){
        if(root==null)return new info(0,0);
        info left=helper(root.left);
        info right=helper(root.right);
        int d=Math.max(left.h+right.h,Math.max(left.d,right.d));
        int h=Math.max(left.h,right.h)+1;
        return new info(d,h);
    }
}