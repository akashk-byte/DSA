class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
       int left =0;
       int max =0;
       int maxlen =0;
       for(int right=0;right<s.length();right++){
        int cost = Math.abs(s.charAt(right)-t.charAt(right));
        max += cost;
        while(max>maxCost){
            max -= Math.abs(s.charAt(left)-t.charAt(left));
            left++;
        } 
        int len = right-left+1;
        maxlen = Math.max(maxlen,len);
       }
       return maxlen;
    }
}