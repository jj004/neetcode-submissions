class Solution {
    public int mySqrt(int x) {
        if(x == 0 || x == 1){
            return x;
        }

        long l = 1;
        long r = x;
        long result = 0;

        while(l <= r){
            long m = l + (r - l) / 2;

            if((m * m) == x) {
                return (int) m;
            } else if((m * m) < x) {
                l = m + 1;
                result = m;
            } else {
                r = m - 1;
            }
        }

        return (int) result;
    }
}