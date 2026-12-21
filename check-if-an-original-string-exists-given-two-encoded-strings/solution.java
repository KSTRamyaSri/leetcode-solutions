class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length(), n2 = s2.length();
        // diff ranges from -999 to 999, shifted by +1000
        boolean[][][] visited = new boolean[n1 + 1][n2 + 1][2000];
        return dfs(s1, s2, 0, 0, 0, visited);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, boolean[][][] visited) {
        int n1 = s1.length(), n2 = s2.length();

        if (i == n1 && j == n2) {
            return diff == 0;
        }

        int offsetDiff = diff + 1000;
        if (visited[i][j][offsetDiff]) {
            return false;
        }
        visited[i][j][offsetDiff] = true;

        // 1. Expand digits in s1 when diff <= 0
        if (i < n1 && Character.isDigit(s1.charAt(i)) && diff <= 0) {
            int val = 0;
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, visited)) {
                    return true;
                }
            }
            return false;
        }

        // 2. Expand digits in s2 when diff >= 0
        if (j < n2 && Character.isDigit(s2.charAt(j)) && diff >= 0) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, visited)) {
                    return true;
                }
            }
            return false;
        }

        // 3. Match exact letters when aligned
        if (diff == 0) {
            if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                return dfs(s1, s2, i + 1, j + 1, 0, visited);
            }
        }
        // 4. Consume a letter in s2 against s1's wildcard
        else if (diff > 0) {
            if (j < n2) {
                return dfs(s1, s2, i, j + 1, diff - 1, visited);
            }
        }
        // 5. Consume a letter in s1 against s2's wildcard
        else {
            if (i < n1) {
                return dfs(s1, s2, i + 1, j, diff + 1, visited);
            }
        }

        return false;
    }
}
