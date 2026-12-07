class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int cntBuck = 0;
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) != 'H') continue;
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                cntBuck++;      
                i += 2;        
            } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                cntBuck++;      
            } else {
                return -1;      
            }
        }
        return cntBuck;
    }
}