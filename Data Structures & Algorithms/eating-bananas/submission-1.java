class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int l = 1, r = piles[piles.length-1];

        while (l < r) {
            int m = l + (r - l) / 2, sum =0;
            for(int i =0; i<piles.length; i++){
                sum+=(int) Math.ceil((double) piles[i] / m);
            }

            if(sum>h){
                l=m+1;
            }else{
                r = m;
            }

        }
        return l;
    }
        
}
