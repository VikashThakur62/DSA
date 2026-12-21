class Solution {
    Boolean[][][] memo;
    String s1, s2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        memo = new Boolean[41][41][2001];

        return dfs(0, 0, 0);
    }
    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }
        boolean result = false;
        if (i < s1.length() && j < s2.length()
                && diff == 0
                && s1.charAt(i) == s2.charAt(j)
                && !Character.isDigit(s1.charAt(i))) {
            result = dfs(i + 1, j + 1, 0);
        }
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < s1.length()
                    && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) {
                    result = true;
                }
            }
        }
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < s2.length()
                    && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) {
                    result = true;
                }
            }
        }
        if (diff > 0 && j < s2.length()
                && !Character.isDigit(s2.charAt(j))) {
            result = dfs(i, j + 1, diff - 1);
        }
        if (diff < 0 && i < s1.length()
                && !Character.isDigit(s1.charAt(i))) {
            result = dfs(i + 1, j, diff + 1);
        }
        memo[i][j][diff + 1000] = result;
        return result;
    }
}