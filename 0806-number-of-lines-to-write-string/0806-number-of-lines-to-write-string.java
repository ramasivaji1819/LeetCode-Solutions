class Solution {
    public static int[] numberOfLines(int[] widths, String s) {
//        int a
        int sum = 0;
        int line = 1;
        int[] result = new int[2];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int num = ch - 'a';
            System.out.println(num);
            if(sum + widths[num]>100){
                line++;
                sum = widths[num];
                System.out.println("sum : " + sum + "  | " + " line : " + line + " | " + " i " + i);
            }else {
                sum += widths[num];
                System.out.println("num : " + num + " | " +  " i :" + (i )+ " | " +  " ch :" + ch +" | "+" sum : " + sum + " | " + " num[i] : " + widths[num]);
            }

        }
        System.out.println("Line : " + line + " | " + " last line sum :" + sum);
        result[0] = line;
        result[1] = sum;
        return result;
    }
}