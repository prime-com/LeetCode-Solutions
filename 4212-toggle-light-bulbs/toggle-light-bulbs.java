class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] state = new boolean[101];

        for (int i = 0; i < bulbs.size(); i++) {
            int num = bulbs.get(i);
            state[num] = !state[num];
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (state[i]) {
                ans.add(i);
            }
        }

        return ans;
    }
}