class Solution {
    public static String replaceDigits(String s) {
        String re ="";
        String c = "abcdefghijklmnopqrstuvwxyz";
        char prev = s.charAt(0);
        for(int k = 0;k<s.length();k++){
            char ch = s.charAt(k);
            if(c.contains(Character.toString(ch))){
                re += ch;
                prev = ch;
            }else{
                int i = prev - 'a';
                int j = ch - '0';
                re += c.charAt(i+j);
                prev = c.charAt(i+j);
            }
        }
        return re;
    }
}