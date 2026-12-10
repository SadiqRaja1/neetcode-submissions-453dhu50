class Solution {
    public int maxFrequency(int[] nums, int k) {
        int n = nums.length;
        if(n == 0) return 0;
        Arrays.sort(nums);
        int ans = 0;
        int l=0;
        int sum = 0;
        for(int r=0; r<n;r++) {
            sum +=nums[r];
            while(((r-l)+1)*nums[r] - sum > k) {
                sum -= nums[l];
                l++;
            }
            ans = Math.max(ans,(r-l)+1);
        }
        return ans;
        
    }
}