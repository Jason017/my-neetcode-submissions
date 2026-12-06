class Solution {
    public int maxProfit(int[] prices) {
        int res = 0, l = 0;
        for (int r = 1; r < prices.length; r++) {
            if (prices[r] > prices[l]) {
                res = Math.max(res, prices[r] - prices[l]);
            } else {
                l = r;
            }
        }
        return res;
    }
}
