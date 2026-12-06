/*


*/
class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;
        for (int l = 0; l < prices.length - 1; l++) {
            for (int r = l + 1; r < prices.length; r++) {
                if (prices[r] <= prices[l]) {
                    continue;
                }
                res = Math.max(res, prices[r] - prices[l]);
            }
        }
        return res;
    }
}
