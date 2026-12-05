/*
axyy
l
 r

res: ax
counter: a x y

*/

class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s.length() == 0) return 0;

        int[] counter = new int[128];
        int res = 0;
        int l = 0, r = 0;

        while (r < s.length()) {
            while (l < r && counter[s.charAt(r)] > 0) {
                counter[s.charAt(l)]--;
                l++;
            }
            if (counter[s.charAt(r)] == 0) {
                counter[s.charAt(r)]++;
                res = Math.max(res, r - l + 1);
            }
            r++;
        }
        // aab
        // l
        //  r
        // 
        return res;
    }
}
