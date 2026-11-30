class Solution {
    public int singleNumber(int[] nums) {
        Arrays.sort(nums);
        Stack<Integer> s = new Stack<>();
        for(int i : nums){
            if(s.isEmpty()){
                s.push(i);
            }else if(s.peek() == i){
                s.pop();
            }else{
                s.push(i);
            }
        }
        return s.get(0);
    }
}