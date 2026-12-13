// Question: https://leetcode.com/problems/unique-paths/description/

class UniquePaths {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];

        Arrays.fill(dp, 1);
        for (int i = 1; i < m; i++) {
            // 1. For each row, only 1 way to reach the left-most cell from top-left cell (i.e: by moving down).
            dp[0] = 1;
            for (int j = 1; j < n; j++) {
                dp[j] += dp[j - 1];
            }
        }

        return dp[n - 1];
    }
}
