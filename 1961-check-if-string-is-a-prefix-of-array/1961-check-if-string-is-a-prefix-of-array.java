class Solution {
    public static boolean isPrefixString(String s, String[] words) {
        String re = "";
        for(int i = 0;i<words.length;i++){
            re+= words[i];
            if(s.equals(re)){
                return true;
            }
        }
        return false;
    }
}