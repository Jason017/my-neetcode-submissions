class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;
        for (int r = 1; r < prices.length; r++) {
            int l = 0;
            while (l < r) {
                if (prices[r] > prices[l]) {
                    res = Math.max(res, prices[r] - prices[l]);
                }
                l++;
            }
        }
        return res;
    }
}
