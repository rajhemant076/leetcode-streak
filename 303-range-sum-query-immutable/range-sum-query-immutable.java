class NumArray {
    int ans[];

    public NumArray(int[] nums) {
        this.ans=new int[nums.length];
        ans[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            ans[i]=ans[i-1]+nums[i];

        }
        
    }
    
    public int sumRange(int left, int right) {
        left=left-1;
        if(left<0)return ans[right];
        return ans[right]-ans[left];
        
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */