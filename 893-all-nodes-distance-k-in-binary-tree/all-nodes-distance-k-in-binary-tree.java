/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        HashMap<TreeNode,TreeNode> map=new HashMap<>();
        buildParent(root,null,map);
        Queue<TreeNode> q=new LinkedList<>();
        Set<TreeNode> visited=new HashSet<>();
        int dist=0;
        q.add(target);
        visited.add(target);
        while(!q.isEmpty()){
            int size=q.size();
            if(dist==k){
                List<Integer> list=new ArrayList<>();
                for(TreeNode node:q)list.add(node.val);
                return list;
            }
            for(int i=0;i<size;i++){
                TreeNode node=q.remove();
                if(node.left!=null && !visited.contains(node.left)){
                    q.add(node.left);
                    visited.add(node.left);
                }
                if(node.right!=null && !visited.contains(node.right)){
                    q.add(node.right);
                    visited.add(node.right);
                }
                TreeNode parent=map.get(node);
                if(parent!=null && !visited.contains(parent)){
                    q.add(parent);
                    visited.add(parent);
                }
            }
            dist++;
        }
        return new ArrayList<>();

    }
    public void buildParent(TreeNode root,TreeNode parent,HashMap<TreeNode,TreeNode> map){
        if(root==null)return ;
        map.put(root,parent);
        buildParent(root.left,root,map);
        buildParent(root.right,root,map);
    }
}