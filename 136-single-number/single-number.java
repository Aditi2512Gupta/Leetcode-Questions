class Solution {
    public int singleNumber(int[] nums) {
        // O(n) time, O(1) space
        // XOR cancels duplicates, a ^ a = 0

        int result = 0;

        for(int n: nums) {
            result ^= n;
        }

        return result;
    }
}