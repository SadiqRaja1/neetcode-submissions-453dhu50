class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int l=0;
        int r=0;
        Set<Integer> map = new HashSet<>();
        while(r<nums.length) {
            if((r-l) > k){
                    map.remove(nums[l]);
                l++;
            }
            if(map.contains(nums[r])) {
                return true;
            }
            map.add(nums[r]);
            r++;
        }
        return false;
    }
}