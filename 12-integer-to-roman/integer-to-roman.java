class Solution {
    public String intToRoman(int num) {
        int[] v={1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] sy= {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        String s= "";
        for(int i=0;i<v.length;i++) {
            while(num>=v[i]) {
                s+=sy[i];
                num-=v[i];
            }
        }
        return s;
    }
}