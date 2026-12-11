
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int d = t.length();
        if (n > d)
            return false;
        int i = 0;
        int j = 0;
        for (int k = 0; k < d; k++) {
            char ch = t.charAt(k);
            if (s.charAt(i) == (ch))
                i++;
            i = Math.max(i, j + 1);
            if (s.charAt(j) == (ch))
                j++;
            if (i == n || j == n)
                return true;
        }
        return false;
    }
}