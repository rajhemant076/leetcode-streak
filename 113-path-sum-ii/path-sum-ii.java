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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
       List<Integer> temp=new ArrayList<>();
       List<List<Integer>> list=new ArrayList<>();
       helper(temp,list,targetSum,root);
       return list;

    }
    public void helper(List<Integer> temp,List<List<Integer>> list,int sum,TreeNode root){
        if(root==null)return;
        temp.add(root.val);
        sum-=root.val;
        if(sum==0 && root.left==null && root.right==null)list.add(new ArrayList<>(temp));
        if(root.left!=null)
        helper(temp,list,sum,root.left);
        if(root.right!=null)
        helper(temp,list,sum,root.right);
        temp.remove(temp.size()-1);

    }
}