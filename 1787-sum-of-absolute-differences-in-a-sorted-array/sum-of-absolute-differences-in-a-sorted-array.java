
class Solution {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;
        long total = 0;

        for (int x : nums) {
            total += x;
        }

        long leftSum = 0;
        int ans[] = new int[n];

        for (int i = 0; i < n; i++) {
            long rightSum = total - leftSum - nums[i];

            long left = (long) nums[i] * i - leftSum;
            long right = rightSum - (long) nums[i] * (n-i-1);

            ans[i] = (int)(left + right);

            leftSum += nums[i];
        }

        return ans;
    }
}
