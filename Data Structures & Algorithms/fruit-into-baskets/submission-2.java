class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> map = new HashMap<>();
        int l = 0;
        int ans = 0;
        int n = fruits.length;
        for(int r=0; r<n; r++) {
            map.put(fruits[r], map.getOrDefault(fruits[r],0)+1);

            if(map.size() > 2){
                int fruit = fruits[l];
                map.put(fruit, map.get(fruit)-1);
                if(map.get(fruit) == 0){
                    map.remove(fruit);
                }
                l++;
            }

            ans = Math.max(ans, (r-l)+1);
        }
        return ans;
    }
}