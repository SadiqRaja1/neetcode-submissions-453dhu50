class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min = Integer.MAX_VALUE;
        int ans = 0;
        int n = nums.length;
        for(int i=0; i<n; i++) {
            int helper = nums[i];
            if(helper >= target) {return 1;}
            for(int j=i+1; j<n; j++){
                helper += nums[j];
                if(helper >= target) {
                    if((j-i)+1 < min){
                        min = (j-i)+1;
                        ans = min;
                    }
                }
            }
        }
        return ans;
    }
}