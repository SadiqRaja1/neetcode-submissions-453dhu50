class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int l=0;
        int r=0;
        Map<Integer, Integer> map = new HashMap<>();
        while(r<nums.length) {
            while((r-l) > k){
                if(map.containsKey(nums[l]) && map.get(nums[l]) <= l){
                    map.remove(nums[l]);
                }
                l++;
            }
            if(map.containsKey(nums[r])) {
                return true;
            }
            map.put(nums[r], r);
            r++;
        }
        return false;
    }
}