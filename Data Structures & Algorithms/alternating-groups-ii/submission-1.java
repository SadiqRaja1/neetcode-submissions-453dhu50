class Solution {
    public int numberOfAlternatingGroups(int[] colors, int k) {
        int n = colors.length;
        if(k == 1){return n;}
        int altLen = 1;
        int prevInd = 0;
        int currInd = 1;
        int count = 0;
        for(int r = 1; r<n+(k-1); r++) {
            if(currInd == n){
                currInd = 0;
            }

            if(colors[prevInd] != colors[currInd]) {
                altLen++;
            }else {
                altLen = 1;
            }

            if(r >= k-1 && altLen >= k){
                count++;
            }

            prevInd = currInd;

            currInd++;
        }

        return count;
    }
}
