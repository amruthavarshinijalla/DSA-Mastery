class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int n=arr.length;
        int t=0;
        int c=0;
        int sum=0;
        for (int num:arr) {
            t+=num;
        }
        if (t%3!=0) return false;
        int target=t/3;
        for (int i=0;i<n;i++) {
            sum+=arr[i];
            if (sum==target) {
                c++;
                sum = 0;
            }
        }
        return c>=3;
    }
}