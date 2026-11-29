class Solution {
    public int[] singleNumber(int[] nums) {
        int xor = nums[0];
        int m = 0;
        int k = 0;
        for (int i = 1; i < nums.length; i++) {
            xor = xor ^ nums[i];
        }
        int rightsetbit = xor & (-xor);
        for (int i = 0; i < nums.length; i++) {
            if ((rightsetbit & nums[i] )!=0) {
                m = m ^ nums[i];
            } else {
                k = k ^ nums[i];
            }
        }
        return new int[] { m, k };
    }
}