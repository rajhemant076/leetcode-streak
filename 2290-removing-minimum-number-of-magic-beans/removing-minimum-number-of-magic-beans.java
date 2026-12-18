class Solution {
    public long minimumRemoval(int[] beans) {
        int max = 100000;
        int[] freq = new int[max + 1];

        long sum = 0;

        for (int x : beans) {
            freq[x]++;
            sum += x;
        }

        long ans = Long.MAX_VALUE;
        int count = 0;

        for (int i = max; i >= 1; i--) {
            count += freq[i];

            if (freq[i] > 0) {
                long removed = sum - (long) i * count;
                ans = Math.min(ans, removed);
            }
        }

        return ans;
    }
}