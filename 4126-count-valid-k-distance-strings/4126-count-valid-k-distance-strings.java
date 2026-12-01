class Solution {
    public static int countValidStrings(int n, int k) {
        long MOD = 1_000_000_007L;

        long num = 1;
        long num2 = 1;

        for (int i = 0; i < k; i++) {
            num = (num * 26) % MOD;
        }

        for (int i = 0; i < n - k; i++) {
            num2 = (num2 * 25) % MOD;
        }

        return (int) ((num * num2) % MOD);
    }
}