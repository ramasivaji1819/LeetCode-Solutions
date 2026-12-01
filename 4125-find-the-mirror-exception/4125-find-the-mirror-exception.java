class Solution {
    public static int findMirrorException(int[] nums) {
		Set<Integer> s = new HashSet<>();
		int result = 0;

		for(int i : nums){
			s.add(i);
		}
		Integer[] arr = s.toArray(new Integer[0]);
		for(int i =0 ;i<s.size();i++){
			if(!s.contains(reverse(arr[i]))){
				result = arr[i];
			}
		}
		if(result > 1){
			return result;
		}
		return -1;
	}
	static int reverse(int n){
		int num = 0;
		while(n>0){
			int d = n%10;
			num = (num * 10) + d;
			n/=10;
		}
		return num;
	}
}