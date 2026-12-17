class Solution {
    public int longestArithmetic(int[] nums) {
        int a=0;
        int n=nums.length;
        int i=1;
        while (true) {
            int s = i-1;
            int d = nums[i]-nums[i-1];
            i++;
            while (i<n &&nums[i]-nums[i-1] == d)
                i++;
            if (s>=2&&nums[s]-nums[s-2] == d*2)
                a=Math.max(a, i-s + 2);
            else
                a=Math.max(a,i -Math.max(s-1,0));
            if (i==n)
                return a;

            if (i< n-1 && nums[i+1]-nums[i-1] == d*2) {
                int j = i+2;
                while (j<n&&nums[j]-nums[j-1]==d)
                    j++;
                a = Math.max(a,j-s);
            } else
                a = Math.max(a,i-s+1);
        }
    }
}