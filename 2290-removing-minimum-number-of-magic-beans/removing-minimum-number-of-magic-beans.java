class Solution {
    public long minimumRemoval(int[] beans) {
        Arrays.sort(beans);
        long sum=0;
        for(int x:beans)sum+=x;
        long min=Long.MAX_VALUE;
        for(int i=0;i<beans.length;i++){
            long removed=(long)(beans.length-i)*beans[i];
            min=Math.min(min,sum-removed);
        }
        return min;
    }
}