class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long max = nums[0];
        for(int i=0;i<n;i++){
            if(nums[i]<0){
                nums[i] = -nums[i];
            }
            if(max<nums[i]){
                max = nums[i];
            }
        }
        Arrays.sort(nums);
        return (long)Math.pow(10,5)*max*nums[n-2];
    }
}