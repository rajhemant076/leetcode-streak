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
    public int sumNumbers(TreeNode root) {
        List<String> list=pathSum(root);
        long ans=0;
        for(int i=0;i<list.size();i++){
            ans+=Integer.parseInt(list.get(i));
        }
        return (int)ans;
    }
     public List<String> pathSum(TreeNode root) {
    //    List<String> temp=new ArrayList<>();
       List<String> list=new ArrayList<>();
       helper(new StringBuilder(),list,root);
       return list;

    }
    public void helper(StringBuilder sb,List<String> list,TreeNode root){
        if(root==null)return;
        sb.append(root.val);
        if( root.left==null && root.right==null)list.add(sb.toString());
        if(root.left!=null)
        helper(sb,list,root.left);
        if(root.right!=null)
        helper(sb,list,root.right);
        sb.deleteCharAt(sb.length()-1);

    }
}