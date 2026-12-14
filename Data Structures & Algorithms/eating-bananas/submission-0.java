class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = Integer.MIN_VALUE;

        for(int p : piles) {
            max = Math.max(p, max);
        }

        int l = 1;
        int r = max;
        int res = r;

        while(l <= r) {
            int k = l + (r-l)/2;

            int totalTime = 0;

            for(int p : piles) {
                totalTime += Math.ceil((double) p/k);
            }

            if(totalTime <= h) {
                res = k;
                r = k - 1;
            } else {
                l = k + 1;
            }
        }

        return res;
    }
}
