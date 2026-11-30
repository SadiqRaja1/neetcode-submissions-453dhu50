class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int l=0;
        int r=0;
        Map<Integer, Integer> map = new HashMap<>();
        while(r<nums.length) {
            if(map.containsKey(nums[r])) {
                int prevInd = map.get(nums[r]);
                if(Math.abs(prevInd-r) <=k){
                    return true;
                }
            }
            map.put(nums[r],r);
            r++;
        }
        return false;
    }
}