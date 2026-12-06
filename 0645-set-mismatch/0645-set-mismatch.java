class Solution {
    public int[] findErrorNums(int[] nums) {
        int arr[] = new int[2];
        for (int i = 0; i < nums.length; i++) {
            int ab = Math.abs(nums[i]);
            int position = ab - 1;
            if (nums[position] < 0) {
                arr[0] = ab;
            } else {
                nums[position] = -nums[position];
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                arr[1] = i + 1;
            }
        }
        return arr;
    }
}