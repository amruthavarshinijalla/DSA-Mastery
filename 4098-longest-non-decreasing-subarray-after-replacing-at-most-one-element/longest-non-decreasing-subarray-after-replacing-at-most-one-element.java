class Solution {
    public int longestSubarray(int[] nums) {
        int c1 = 0, c2 = 1, n = nums.length, ans = 1;
        if (n == 1) return 1;
        while (c2 < n && nums[c2 - 1] <= nums[c2])
            c2++;
        ans = c2;
        while (c2 < n) {
            int prev = c2;
            c2++;
            while (c2 < n && nums[c2 - 1] <= nums[c2])
                c2++;
            int start = c1;
            c1 = prev;
            if ((c1 - 2 < start || nums[c1 - 2] <= nums[c1]) ||
                (c1 + 1 < n && nums[c1 + 1] >= nums[c1 - 1])) {
                ans = Math.max(ans, c2 - start);
            } else {
                ans = Math.max(ans, c1 - start + 1);
            }
            ans = Math.max(ans, c2 - c1 + 1);
        }
        return ans;
    }
}