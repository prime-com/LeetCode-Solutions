class Solution {
    public int maxRepeating(String sequence, String word) {
        int ans = 0;
        String repeated = word;
        while (sequence.contains(repeated)) {
            ans++;
            repeated += word;
        }
        return ans;
    }
}