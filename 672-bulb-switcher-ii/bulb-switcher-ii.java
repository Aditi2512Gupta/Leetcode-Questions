class Solution {
    public int flipLights(int n, int presses) {
        int m = Math.min(n, 6);
        int mask = (1 << m) - 1;

        Set<Integer> set = new HashSet<>();
        set.add(mask);

        int[] buttons = {mask, 0b101010 & mask, 0b010101 & mask, 0b001001 & mask};

        for (int p = 0; p < presses; p++) {
            Set<Integer> next = new HashSet<>();

            for (int state : set) {
                for (int b : buttons) {
                    next.add(state ^ b);
                }
            }

            set = next;
        }

        return set.size();
    }
}
