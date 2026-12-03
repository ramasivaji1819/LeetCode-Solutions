class Solution {
    public static boolean isSubsequence(String s, String t) {
    int count = 0;
    for(int j = 0; j < t.length(); j++) {
        if(count < s.length() && s.charAt(count) == t.charAt(j)) {
            count++;
        }
    }
    return count == s.length();
    }
}