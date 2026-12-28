class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Record coverage ranges of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Build coverage status using prefix sums
        boolean[] covered = new boolean[n];
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            covered[i] = active > 0;
        }

        // Step 3: Greedily place new bulbs to cover dark positions
        int added = 0;
        int i = 0;
        while (i < n) {
            if (!covered[i]) {
                added++;
                i += 3; // Bulb placed at i + 1 covers i, i + 1, and i + 2
            } else {
                i++;
            }
        }

        return added;
    }
}
