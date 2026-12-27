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
    public int minimumOperations(TreeNode root) {
        Queue<TreeNode> q=new LinkedList<>();
        int ans=0;
        if(root==null)return 0;
        q.add(root);
        while(!q.isEmpty()){
            int size=q.size();
            int arr[]=new int[size];
            for(int i=0;i<size;i++){
                TreeNode node=q.remove();
                arr[i]=node.val;
                if(node.left!=null)q.add(node.left);
                if(node.right!=null)q.add(node.right);
            }
            ans+=helper(arr);

        }
        return ans;
    }
    public int helper(int arr[]){
        HashMap<Integer,Integer> map=new HashMap<>();
        int sorted[]=arr.clone();
        Arrays.sort(sorted);
        int count=0;
        for(int i=0;i<arr.length;i++)map.put(arr[i],i);
        for(int i=0;i<arr.length;i++){
            if(arr[i]==sorted[i])continue;
            int j=map.get(sorted[i]);
            map.put(arr[j],i);
            map.put(arr[i],j);
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            count++;
        }
        return count;
    }
}