class Solution {
    public static boolean detectCapitalUse(String word) {
        String s = word.toUpperCase();
        if(word.length() < 2 || word.equals(s)){
            return true;
        }
        for(int i =1;i<word.length();i++){
            char ch = word.charAt(i);
            int value = (int) ch;
            if(value<97){
                System.out.println(ch);
                return false;
            }
        }
        return true;
    }
}