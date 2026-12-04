class Solution {
    public int firstMatchingIndex(String s) {
       int min = Integer.MAX_VALUE;
       int n = s.length();
       for(int i = 0;i<n;i++){
        char ch = s.charAt(i);
        if(ch == s.charAt(n-i-1)){
            int j = i;
            min = Math.min(min,j);
        }
       }
       if(min == Integer.MAX_VALUE){
        return -1;
       }
       return min;

    }
}