class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int MaxSum = Integer.MIN_VALUE;
        int Sum1 = 0;
        int MinSum = Integer.MAX_VALUE;
        int Sum2 = 0;
        for (int i = 0; i < nums.length; i++) {
            Sum1 += nums[i];
            Sum2 += nums[i];
            MaxSum = Math.max(Sum1, MaxSum);
            MinSum = Math.min(Sum2, MinSum);
            if (Sum1 < 0) {
                Sum1 = 0;
            }
            if (Sum2 > 0) {
                Sum2 = 0;
            }
        }
        return Math.max(Math.abs(MinSum), MaxSum);
    }
}