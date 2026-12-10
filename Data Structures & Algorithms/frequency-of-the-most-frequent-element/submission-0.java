class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        int max = 0;
        for(int i=n-1; i>=0; i--) {
            int helper = k;
            int count = 1;
            for(int j=i-1; j>=0; j--) {
                if(nums[j] == nums[i]) {
                    count++;
                }else if(helper != 0 && (helper - (nums[i] - nums[j])) >=0){
                    helper -= (nums[i] - nums[j]);
                    count++;
                }
            }
            max = Math.max(max, count);
        }
        return max;
    }
}