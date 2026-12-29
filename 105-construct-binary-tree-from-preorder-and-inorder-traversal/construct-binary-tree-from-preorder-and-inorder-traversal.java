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
    int index=0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return helper(preorder,inorder,0,inorder.length-1);
    }
    public TreeNode helper(int[] preorder,int inorder[],int s,int e){
        if(s>e)return null;
        int val=preorder[index++];
        TreeNode root=new TreeNode(val);
        int mid=findMid(val,inorder,s,e);
        root.left=helper(preorder,inorder,s,mid-1);
        root.right=helper(preorder,inorder,mid+1,e);
        return root;
    }
    public int findMid(int val,int[] inorder,int s,int e){
        for(int i=s;i<=e;i++){
            if(inorder[i]==val)return i;
        }
        return -1;
    }
}