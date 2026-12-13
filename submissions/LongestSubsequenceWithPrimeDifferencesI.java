// Question: https://leetcode.com/problems/longest-subsequence-with-prime-differences-i/description/

class LongestSubsequenceWithPrimeDifferencesI {
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int result = 0;
        int[] dp = new int[n];
        boolean[] isPrime = new boolean[n];
        boolean isTest = false;

        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i * i < n; i++) {
            if (isPrime[i]) {
                for (int j = i + i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        if (isTest) {
            System.out.println("nums: " + Arrays.toString(nums) + "\n\nisPrime (index): " + Arrays.toString(isPrime) + "\n------------------------------------------");
        }

        for (int i = 0; i < n; i++) {
            dp[i] = 1;

            for (int j = 0; j < i; j++) {
                if (isPrime[i - j]) {
                    dp[i] = 1 + dp[j];
                }
            }

            result = Math.max(dp[i], result);
            if (isTest) {
                System.out.println(" * ending at index " + i + " | dp: " + Arrays.toString(dp));
            }
        }
        if (isTest) {
            System.out.println("------------------------------------------\nresult: " + result);
        }

        return result;
    }
}
