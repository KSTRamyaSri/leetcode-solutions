class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        // 1. Build diffs: d[i] = nums[i+1] - nums[i]
        // Use long to avoid overflow: nums can be up to 1e9, diff up to 2e9
        int m = n - 1;
        long[] d = new long[m];
        for (int i = 0; i < m; i++) {
            d[i] = (long) nums[i + 1] - nums[i];
        }

        // 2. left[i] = length of equal-diff run ending at i
        int[] left = new int[m];
        int[] right = new int[m];
        int maxRun = 1;
        for (int i = 0; i < m; i++) {
            if (i > 0 && d[i] == d[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
            maxRun = Math.max(maxRun, left[i]);
        }

        // 3. right[i] = length of equal-diff run starting at i
        for (int i = m - 1; i >= 0; i--) {
            if (i < m - 1 && d[i] == d[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Case 1: Replace an edge element -> extend any run by 1 element
        // maxRun diffs = maxRun + 1 elements, +1 more = maxRun + 2
        int ans = Math.min(maxRun + 2, n);

        // Case 2: Replace interior element nums[j], j = 1 .. n-2
        // This changes d[j-1] and d[j], but their sum stays same:
        // sum = nums[j+1] - nums[j-1]
        for (int j = 1; j <= n - 2; j++) {
            long s = d[j - 1] + d[j];
            // New diff must be s / 2, so s must be even to glue both sides.
            // We check with 2 * d == s to avoid division / odd case.

            int l = 0;
            // Left run is the run ending at j-2
            if (j >= 2 && 2 * d[j - 2] == s) {
                l = left[j - 2];
            }

            int r = 0;
            // Right run is the run starting at j+1
            if (j + 1 < m && 2 * d[j + 1] == s) {
                r = right[j + 1];
            }

            // l diffs + 2 new diffs + r diffs = l+2+r diffs
            // elements = diffs + 1
            int totalElements = l + 2 + r + 1;
            ans = Math.max(ans, Math.min(totalElements, n));
        }

        return ans;
    }
}
