
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int lo = 1;
        int hi = 0;

        for (int pile : piles) {
            hi = Math.max(hi, pile);
        }

        int ans = hi;

        while (lo <= hi) {

            int rate = lo + (hi - lo) / 2;

            long currTime = 0;

            for (int pile : piles) {
                currTime += (int) Math.ceil((double) pile / rate);
            }

            if (currTime <= h) {
                ans = rate;
                hi = rate - 1;
            } else {
                lo = rate + 1;
            }
        }

        return ans;
    }
}
