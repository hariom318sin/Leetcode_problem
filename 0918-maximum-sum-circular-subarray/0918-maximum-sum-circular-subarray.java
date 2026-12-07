class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int Total = 0;
        int MaxSum = Integer.MIN_VALUE;
        int MinSum = Integer.MAX_VALUE;
        int sum1 = 0;
        int sum2 = 0;

        for (int i = 0; i < nums.length; i++) {
            Total += nums[i];
            sum1 += nums[i];
            sum2 += nums[i];
            MaxSum = Math.max(sum1, MaxSum);
            MinSum = Math.min(sum2, MinSum);
            if (sum1 < 0) {
                sum1 = 0;
            }
            if (sum2 > 0) {
                sum2 = 0;
            }

        }
        if (MaxSum < 0) {
            return MaxSum;
        }
        return Math.max(MaxSum, Total - MinSum);

    }
}