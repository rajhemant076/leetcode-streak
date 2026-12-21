class Solution {
    public int[] twoSum(int[] nums, int target) {
        int arr[][]=new int[nums.length][2];
        for(int i=0;i<nums.length;i++){
            arr[i][0]=nums[i];
            arr[i][1]=i;
        }

        Arrays.sort(arr,(a,b)->Integer.compare(a[0],b[0]));

        int s=0;
        int e=nums.length-1;
        while(s<=e){
            if(arr[s][0]+arr[e][0]==target){
                return new int[]{arr[s][1],arr[e][1]};
            }
            else if(arr[s][0]+arr[e][0]<target){
                s++;
            }
            else {
                e--;
            }
        }
        return new int[]{-1,-1};
    }
}