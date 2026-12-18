class Solution {
    public int[] productExceptSelf(int[] nums) {
        int ans[]=new int[nums.length];
        int p=1;
        int c=0;
        int index=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                index=i;
                c++;
            }
            else{
                p*=nums[i];
            }
        }
        if(c>1){
            return ans;
        }
        if(c==1){
            ans[index]=p;
            return ans;

        }
        
        
        
        Arrays.fill(ans,p);
        for(int i=0;i<nums.length;i++){
            ans[i]=ans[i]/nums[i];
        }
        return ans;
    }
}