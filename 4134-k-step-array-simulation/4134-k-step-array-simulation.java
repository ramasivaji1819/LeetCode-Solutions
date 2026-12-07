
class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int[] re = new int[n];
        for (int j = 0; j < k; j++) {
            System.arraycopy(nums, 0, re, 0, n);
            for (int i = 0; i < n; i++) {
                if (i > 0 && nums[i] > nums[i - 1]) {
                    re[i]++;
                }
                if (i < n - 1 && nums[i] <= nums[i + 1]) {
                    re[i]--;
                }
            }
            System.arraycopy(re, 0, nums, 0, n);
        }
        return nums;
    }
}
