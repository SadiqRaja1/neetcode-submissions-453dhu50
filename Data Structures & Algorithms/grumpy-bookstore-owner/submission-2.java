class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int n = customers.length;
        int ans = 0;
        int s = 0;
        int e = 0;
        int withg = 0;
        int notg = 0;
        int max = Integer.MIN_VALUE;
        int  l =0;
        for(int r=0; r<n; r++){
            notg +=customers[r];
            if(grumpy[r] == 0){
                withg +=customers[r];
            }
            if((r-l)+1 == minutes) {
                if(notg-withg > max){
                    //if(notg > max){
                        max = notg-withg;
                        System.out.println(max);
                        s=l;
                        e=r;
                    //}
                }
                notg -= customers[l];
                if(grumpy[l] == 0){
                    withg -= customers[l];
                }
                l++;
            }
        }

        System.out.print(s +" "+ e);

        for(int i=0; i<n; i++) {
            if(i >=s && i<=e){
                ans+=customers[i];
            }else if(grumpy[i] == 0){
                ans+=customers[i];
            }
        }
        
        return ans;
    }
}