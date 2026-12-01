class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min = Integer.MAX_VALUE;
        int ans = 0;
        int n = nums.length;
        int helper = 0;
        int l=0;
        int r=0;
        for(r=0; r<n; r++) {
            helper += nums[r];
            while(helper >= target) {
                min = Math.min(min, (r-l)+1);
                ans = min;
                helper -= nums[l];
                l++;
            }
        }
        return ans;
    }
}