class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int l = 0;
        int r = 0;
        int n = nums.length;
        int ans = Integer.MAX_VALUE;
        for(; r<n; r++) {
            if((r-l)+1 == k) {
                ans = Math.min(ans, nums[r]-nums[l]);
                if(n > l){ l++; }
            }
        }
        return ans;
    }
}