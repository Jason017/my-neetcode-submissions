/*
res: ax
counter: a x y

axyy
l
  r
*/

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] counter = new int[128];
        int res = 0;

        for (int l = 0, r = 0; r < s.length(); r++) {
            counter[s.charAt(r)]++;
            while (counter[s.charAt(r)] > 1) {
                counter[s.charAt(l++)]--;
            }
            res = Math.max(res, r - l + 1);
        }

        return res;
    }
}
