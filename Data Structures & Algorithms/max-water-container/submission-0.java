/*
1,7,2,5,4,7,3,6

l             r
res: 
7 * 1


if nums[l] <= nums[r]
    nums[l] * r-l
    l++
else if nums[l] > nums[r]
    nums[r] * r-l
    r--

7 6 5 4 3 2 1
6 5 4 3 2 1 7

*/

class Solution {
    public int maxArea(int[] heights) {
        int res = 0;
        int l = 0, r = heights.length - 1;
        
        while (l < r) {
            int hl = heights[l], hr = heights[r];
            res = Math.max(res, Math.min(hl, hr) * (r - l));

            if (hl >= hr) {
                r--;
            } else {
                l++;
            }
        }
        return res;
    }
}
