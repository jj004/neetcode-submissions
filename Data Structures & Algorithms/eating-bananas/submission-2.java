class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int result = Integer.MAX_VALUE;
        int max = findMax(piles);

        int l = 0;
        int r = findMax(piles);
        int n = piles.length;

        while(l <= r){
            int k = (l + r) / 2;
            int sum = 0;
            for(int p : piles){
                sum += Math.ceil((double) p / k);
            }

            if(sum <= h){
                result = Math.min(k, result);
                r = k - 1;
            } else {
                l = k + 1;
            }
        }

        return result;
    }

    private int findMax(int[] piles){
        int max = Integer.MIN_VALUE;
        for(int p : piles){
            max = Math.max(p, max);
        }

        return max;
    }
}
