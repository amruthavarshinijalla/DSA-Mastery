class Solution {
    public int pivotIndex(int[] nums) {
        int len = nums.length;
        int rSum = 0;
        int lSum = 0;
        for (int i = 0; i < len; i++) {
            rSum += nums[i];
        }
        for (int i = 0; i < len; i++) {
            if (lSum == rSum - lSum - nums[i]) {
                return i;
            }
            lSum += nums[i];
        }
        return -1;
    }
}