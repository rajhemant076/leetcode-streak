import java.util.*;
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] == b[0] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));

        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        int n=intervals.length;
        int start=intervals[0][0];
        int last=intervals[0][1];
        for(int i=1;i<n;i++){
            if(intervals[i][0]<=last){
                last=Math.max(last,intervals[i][1]);
            }
            else {
                ArrayList<Integer> temp=new ArrayList<>();
                temp.add(start);
                temp.add(last);
                list.add(temp);
            
                start=intervals[i][0];
                last=intervals[i][1];
            }


        }

         ArrayList<Integer> temp = new ArrayList<>();
        temp.add(start);
        temp.add(last);
        list.add(temp);
        int ans[][]=new int[list.size()][2];
        for(int i=0;i<list.size();i++){
            ans[i][0]=list.get(i).get(0);
            ans[i][1]=list.get(i).get(1);

        }
        return ans;
        
    }
}