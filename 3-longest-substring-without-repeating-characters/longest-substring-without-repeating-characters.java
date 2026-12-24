class Solution {
    public int lengthOfLongestSubstring(String str) {
        int max=0;

        int l=0,r=0;
        HashMap<Character,Integer> map=new HashMap<>();

        while(l<str.length() && r<str.length()){
            char ch=str.charAt(r);

            if(map.containsKey(ch) && map.get(ch)>=l) {
                l=map.get(ch)+1;
            }
            map.put(ch,r);
            max=Math.max(r-l+1,max);
            r++;

        }
        return max;


    }
}