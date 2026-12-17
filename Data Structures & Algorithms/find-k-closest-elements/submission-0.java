class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n = arr.length;
        List<Integer> ans = new ArrayList<>();
        int disArr []  = new int [n];
        for(int i=0; i<n; i++){
            disArr[i] = Math.abs(x-arr[i]);
        }
        int startInd = 0;
        int l = 0;
        int helper = 0;
        int min = Integer.MAX_VALUE;
        for(int r=0; r<n; r++){
            helper += disArr[r];
            if((r-l)+1 == k){
                if(min > helper){
                    min = helper;
                    startInd = l;
                }
                helper -= disArr[l];
                l++;
            }

        }
        System.out.println(startInd);
        int stopper = startInd+k;
        for(;startInd<stopper; startInd++){
            ans.add(arr[startInd]);
        }
        
        System.out.println(Arrays.toString(disArr));
        return ans;
    }
}