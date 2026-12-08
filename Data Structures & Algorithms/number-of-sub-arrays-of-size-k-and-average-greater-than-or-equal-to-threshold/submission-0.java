class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int l = 0;
        int count = 0;
        int helper = 0;
        for(int r=0; r<arr.length; r++) {
            helper+=arr[r];
            if((r-l)+1 == k) {
                if(helper/k >= threshold) {
                    count++;
                }
                helper -= arr[l];
                l++;
            }
        }
        return count;
    }
}