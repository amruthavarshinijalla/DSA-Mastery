class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] v=new int[n+1];
        for (int i=0;i<n;i++) {
            if (lights[i]==0) {
                continue;
            }
            int l=Math.max(0,i-lights[i]);
            int r=Math.min(n-1,i+lights[i]);
            v[l]++;
            v[r+1]--;
        }
        int count=0;
        int a=0;
        int c=0;
        for (int i=0;i<n;i++) {
            c+= v[i];
            if (c>0) {
                a+=(count+2)/3;
                count=0;
            } else {
                count++;
            }
        }
        a+=(count + 2)/3;
        return a;
    }
}