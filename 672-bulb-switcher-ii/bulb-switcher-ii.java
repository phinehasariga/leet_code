class Solution {
    public int flipLights(int n, int presses) {
        // The state of all bulbs is completely determined by the first 3 bulbs
        n = Math.min(n, 3);
        
        if (presses == 0) {
            return 1;
        }
        if (presses == 1) {
            return new int[]{2, 3, 4}[n - 1];
        }
        if (presses == 2) {
            return new int[]{2, 4, 7}[n - 1];
        }
        
        // For presses >= 3, all 2^n states are reachable
        return 1 << n; // Equivalent to (int) Math.pow(2, n) -> 2, 4, or 8
    }
}
