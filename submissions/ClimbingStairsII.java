// Question: https://leetcode.com/problems/climbing-stairs-ii/description/

class ClimbingStairsII {
    public int climbStairs(int n, int[] costs) {
        boolean isTest = false;
        int limit = Integer.MAX_VALUE;
        long[] dp = new long[n + 1];

        if (isTest) {
            System.out.print("n: " + n + "\ncosts: " + Arrays.toString(costs) + "\n------------------------------------------");
        }
        for (int i = 1; i < dp.length; i++) {
            long costFromThreeStepsBack = limit;
            long costFromTwoStepsBack = limit;
            long costFromOneStepBack = dp[i - 1] + 1;

            if (i - 2 >= 0) {
                costFromTwoStepsBack = dp[i - 2] + 4;
            }

            if (i - 3 >= 0) {
                costFromThreeStepsBack = dp[i - 3] + 9;
            }

            if (isTest) {
                System.out.println("\ni: " + i + "\n * costFromThreeStepsBack: " + costFromThreeStepsBack + "\n * costFromTwoStepsBack: " + costFromTwoStepsBack + "\n * costFromOneStepBack: " + costFromOneStepBack);
            }
            dp[i] = costs[i - 1] + Math.min(costFromThreeStepsBack, Math.min(costFromTwoStepsBack, costFromOneStepBack));
        }
        if (isTest) {
            System.out.println("------------------------------------------\ndp: " + Arrays.toString(dp));
        }

        return (int) dp[n];
    }
}
