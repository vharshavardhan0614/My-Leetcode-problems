class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        // diff ranges from -999 to +999, shifted by +1000 to fit array indices [0..2000]
        Boolean[][][] memo = new Boolean[m + 1][n + 1][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        // Base case: both strings finished
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }
        
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: s1[i] is a digit -> try all possible numeric interpretations (1, 2, or 3 digits)
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 2: s2[j] is a digit -> try all possible numeric interpretations (1, 2, or 3 digits)
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 3: Both are letters (or one string is finished)
        boolean result = false;
        if (diff == 0) {
            // Must match exact letters
            if (i < s1.length() && j < s2.length() && s1.charAt(i) == s2.charAt(j)) {
                result = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        } else if (diff > 0) {
            // s1 has extra wildcard length; consume a letter from s2
            if (j < s2.length()) {
                result = dfs(s1, s2, i, j + 1, diff - 1, memo);
            }
        } else {
            // s2 has extra wildcard length; consume a letter from s1
            if (i < s1.length()) {
                result = dfs(s1, s2, i + 1, j, diff + 1, memo);
            }
        }

        return memo[i][j][diff + 1000] = result;
    }
}