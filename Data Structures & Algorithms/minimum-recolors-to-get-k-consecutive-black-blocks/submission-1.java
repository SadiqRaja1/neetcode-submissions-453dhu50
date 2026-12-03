class Solution {
    public int minimumRecolors(String blocks, int k) {
         int ans = 0;
        int min = Integer.MAX_VALUE;
        int n= blocks.length();
        if(n == 1){
            if(k == 0 || blocks.charAt(0) == 'B'){
                return 0;
            }else {
                return 1;
            }
        }
        for(int i=0; i<n; i++) {
            int helper = 0;
            if(blocks.charAt(i) == 'B') {
                helper = 1;
            }
            for(int j=i+1; j<n; j++) {
                if(blocks.charAt(j) == 'B') {
                    helper++;
                }
                if(((j-i)+1) == k) {
                    if(((j-i)+1)-helper < min){
                        min = ((j-i)+1)-helper;
                        ans = min;
                        break;
                    }
                }
            }
        }
        return ans;
    }
}