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

// ========================
// Approach 2 — Solution 2
// Added: 2026-12-10
// ========================

import java.util.*;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) return false;

        // 1. Record all positions of each character in s
        BitSet[] posInS = new BitSet[128];
        for (int i = 0; i < 128; i++) {
            posInS[i] = new BitSet(n);
        }
        for (int i = 0; i < n; i++) {
            posInS[s.charAt(i)].set(i);
        }

        // 2. Store allowed replacements (including identity mapping)
        List<Character>[] adj = new ArrayList[128];
        for (int i = 0; i < 128; i++) {
            adj[i] = new ArrayList<>();
            adj[i].add((char) i);
        }
        for (char[] map : mappings) {
            adj[map[0]].add(map[1]);
        }

        // 3. All starting indices [0, n - m] are initially valid
        BitSet validStarts = new BitSet(n - m + 1);
        validStarts.set(0, n - m + 1);

        // 4. Filter valid starting positions for each character in sub
        for (int j = 0; j < m; j++) {
            char target = sub.charAt(j);
            BitSet allowed = new BitSet(n);
            for (char c : adj[target]) {
                allowed.or(posInS[c]);
            }

            // Shift left by j (equivalent to checking index i + j for start i)
            BitSet shifted = allowed.get(j, n);
            validStarts.and(shifted);

            if (validStarts.isEmpty()) return false;
        }

        return !validStarts.isEmpty();
    }
}
