class Solution {
    public int longestPalindrome(String s) {
        int ans = 0;
        boolean hasOdd = false;
        int[] count = new int[128];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i)]++;
        }

        for (int i = 0; i < 128; i++) {
            ans += (count[i] / 2) * 2;
            if (count[i] % 2 == 1) {
                hasOdd = true;
            }
        }

        if (hasOdd) {
            ans++;
        }
        return ans;
    }
}