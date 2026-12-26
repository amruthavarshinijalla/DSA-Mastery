class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n=bulbs.size();
        int[]freq=new int[101];
        for(int i=0;i<n;i++){
            int index=bulbs.get(i);
            if(freq[index]==0){
                freq[index]=1;
            }else{
                freq[index]=0;
            }
        }
        List<Integer>ans=new ArrayList<>();
        for(int i=0;i<101;i++){
            if(freq[i]==1)ans.add(i);
        }
        return ans;
    }
}