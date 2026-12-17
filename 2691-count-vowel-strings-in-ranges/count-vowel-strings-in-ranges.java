class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int n=words.length;
        int ans[]=new int[n];
        ans[0]=isVowel(words[0])?1:0;
        for(int i=1;i<words.length;i++){
            if(isVowel(words[i])){
                ans[i]=ans[i-1]+1;
            }
            else 
            ans[i]=ans[i-1];
        }
        int r[]=new int[queries.length];
        for(int i=0;i<queries.length;i++){
            int left=queries[i][0];
            int right=queries[i][1];
            left=left-1;
            if(left<0)r[i]=ans[right];
            else r[i]=ans[right]-ans[left];

        }
        return r;
    }
    public boolean isVowel(String s){
        int n=s.length();
        HashSet<Character> set=new HashSet<>();
        set.add('a');
        set.add('e');
        set.add('i');
        set.add('o');
        set.add('u');
        return set.contains(s.charAt(0)) && set.contains(s.charAt(n-1));
    }
}