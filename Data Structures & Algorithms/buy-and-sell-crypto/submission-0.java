class Solution {
    public int maxProfit(int[] prices) {
        int[] lp = new int[prices.length];
        int[] rp = new int[prices.length];

        int min = Integer.MAX_VALUE;
        for(int i=0;i<prices.length;i++){
            min = Math.min(min, prices[i]);
            lp[i] = min;
        }

        int max = Integer.MIN_VALUE;
        for(int i=prices.length-1;i>=0;i--){
            max = Math.max(max,prices[i]);
            rp[i] = max;
        }

        int maxProfit = 0;
        for(int i =0;i<prices.length;i++){
            maxProfit = Math.max(maxProfit, rp[i] - lp[i]);
        }
        return maxProfit;
    }
}
