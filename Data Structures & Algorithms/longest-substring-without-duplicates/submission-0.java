/*
axyy
l
 r

res: ax
counter: a x y

*/

class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s.length() > 0) return 0;

        int[] counter = new int[256];
        int res = 0;
        int l = 0, r = 0;

        while (r < s.length()) {
            System.out.println(s.charAt(l));
            if (s.charAt(r) > 0) {
                while (l < r) {
                    counter[s.charAt(l)]--;
                    l++;
                }
            } else {
                counter[s.charAt(r)]++;
                res = Math.max(res, r - l + 1);
                r++;
            }
        }
        return res;
    }
}
