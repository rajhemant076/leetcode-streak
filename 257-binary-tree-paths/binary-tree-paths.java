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
    public List<String> binaryTreePaths(TreeNode root) {
        StringBuilder sb=new StringBuilder();
        return helper(root,sb);

    }
    public List<String> helper(TreeNode root,StringBuilder sb){
        List<String> list=new ArrayList<>();
        if(root==null){
            return list;
        }
        int length=sb.length();
        sb.append(root.val);
        if(root.left==null && root.right==null){
            list.add(sb.toString());
        }
        else {
            sb.append("->");
list.addAll(helper(root.left,sb));
        list.addAll(helper(root.right,sb));
        }
        
        
        sb.setLength(length);
        return list;
    }
}