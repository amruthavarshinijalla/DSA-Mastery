class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> l = new HashMap<>();
        for (int i = 0; i < nums.length; i++)
        {
            if (l.containsKey(nums[i]))
            {
                if (i - l.get(nums[i]) <= k)
                {
                    return true;
                }
            }
            l.put(nums[i], i);  
        }
        return false;
    }
}