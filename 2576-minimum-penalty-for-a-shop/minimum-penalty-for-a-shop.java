class Solution {
    public int bestClosingTime(String customers) {
        int n=customers.length();
        int ls[]=new int[n+1];
        int rs[]=new int[n+1];
        for(int i=1;i<=n;i++){
            ls[i]=ls[i-1]+(customers.charAt(i-1)=='N'?1:0);



        }
        for(int i=n-1;i>=0;i--){
            rs[i]=rs[i+1]+(customers.charAt(i)=='Y'?1:0);
        }
        int minPenalty=Integer.MAX_VALUE;
        int minIndex=-1;
        for(int i=0;i<=n;i++){
            if((ls[i]+rs[i])<minPenalty){
                minPenalty=ls[i]+rs[i];
                minIndex=i;
            }
        }
        return minIndex;
    }
}