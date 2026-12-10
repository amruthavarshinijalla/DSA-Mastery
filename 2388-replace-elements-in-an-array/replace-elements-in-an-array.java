class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> mp = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            mp.put(nums[i], i);
        }
        for(int[] op : operations){
            int a = op[0];
            int b = op[1];
            int idx = mp.get(a);
            nums[idx] = b;
            mp.put(b, idx);

        }

        return nums;
    }
}