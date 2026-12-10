class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        // Step 1: Store all allowed character mappings
        for (char[] m : mappings) {
            map[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Step 2: Try every possible starting position in s
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;

            // Step 3: Compare sub with the current window of s
            for (int j = 0; j < m; j++) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);
                
                // Characters must be equal or replaceable
                if (a != b && !map[a][b]) {
                    match = false;
                    break;
                }
            }
            if (match) return true;
            
        }
        return false;
    }
}
