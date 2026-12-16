// Question: https://leetcode.com/problems/climbing-stairs-ii/description/

class ClimbingStairsII {
    public int climbStairs(int n, int[] costs) {
        boolean isTest = false;
        int INF = Integer.MAX_VALUE;
        long[] dp = new long[n + 1];

        if (n == 1) {
            return 1 + costs[0];
        }

        if (isTest) {
            System.out.print("n: " + n + "\ncosts: " + Arrays.toString(costs) + "\n----------------------------------------");
        }
        for (int i = 1; i < dp.length; i++) {
            long costOneStepBack = 1 + dp[i - 1];
            long costThreeStepsBack = i - 3 >= 0 ? 9 + dp[i - 3] : INF;
            long costTwoStepsBack = i - 2 >= 0 ? 4 + dp[i - 2] : INF;

            if (isTest) {
                System.out.println("\ni: " + i + "\n * costOneStepBack: " + costOneStepBack + "\n * costTwoStepsBack: " + costTwoStepsBack + "\n * costThreeStepsBack: " + costThreeStepsBack);
            }

            dp[i] = costs[i - 1] + Math.min(costOneStepBack, Math.min(costThreeStepsBack, costTwoStepsBack));
        }
        if (isTest) {
            System.out.print("----------------------------------------\ndp: " + Arrays.toString(dp) + "\nresult: " + dp[n]);
        }

        return (int) dp[n];
    }
}
