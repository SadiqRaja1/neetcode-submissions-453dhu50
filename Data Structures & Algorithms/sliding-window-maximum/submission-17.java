class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int ans[] = new int[nums.length-k+1];
        int index = 0;
        int l=0;
        int r=0;
        Deque<Integer> deque = new ArrayDeque<>();
        while(r<nums.length) {
            while(!deque.isEmpty() && deque.peekFirst()<l){
                deque.removeFirst();
            }
            while(!deque.isEmpty() && nums[deque.peekLast()]<=nums[r]) {
                deque.removeLast();
            }
            deque.addLast(r);
            if((r-l)+1 == k){
                ans[index++] = nums[deque.peekFirst()];
                l++;
            }
            r++;
        }
        return ans;
    }
}
