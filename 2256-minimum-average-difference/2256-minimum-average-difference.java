class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;

        for (int num : nums) {
            sum += num;
        }

        long prefix = 0;
        long min = Long.MAX_VALUE;
        int result = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            prefix += nums[i];

            long left = prefix / (i + 1);
            long right = (i == n - 1) ? 0 : (sum - prefix) / (n - i - 1);

            long diff = Math.abs(left - right);

            if (diff < min) {
                min = diff;
                result = i;
            }
        }

        return result;
    }
}