class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int l = 0;
        int r = 0;
        int n = nums.length;
        
        int ans = Integer.MAX_VALUE;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(; r<n; r++) {
            min = Math.min(min, nums[r]);
            max = Math.max(max, nums[r]);
            if((r-l)+1 == k) {
                ans = Math.min(ans, max-min);
                if(min == nums[l]){
                    if(n > l+1) {
                        min = nums[l+1];
                        for(int i=l+1; i<=r; i++) {
                            min = Math.min(min, nums[i]);
                        }
                    }
                    
                }
                if(max == nums[l]) {
                    if(n > l+1) {
                        max = nums[l+1];
                        for(int i = l+1; i<=r; i++) {
                            max = Math.max(max, nums[i]);
                        }
                    }
                    
                }
                if(n > l){ l++; }
            }
        }
        return ans;
    }
}