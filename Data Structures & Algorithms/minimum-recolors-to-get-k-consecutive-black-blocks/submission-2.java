class Solution {
    public int minimumRecolors(String blocks, int k) {
        int l=0;
        int r=0;
        int ans = 0;
        int helper = 0;
        int min = Integer.MAX_VALUE;
        int n = blocks.length();
        while(r<n) {
            if(blocks.charAt(r) == 'B') { helper++; }
            if((r-l)+1 == k ) {
                if(((r-l)+1) - helper < min){
                    min = ((r-l)+1)-helper;
                    ans = min;
                }
                if(blocks.charAt(l) == 'B'){
                    helper--;
                }
                l++;
            }
            r++;
        }
        return ans;
    }
}