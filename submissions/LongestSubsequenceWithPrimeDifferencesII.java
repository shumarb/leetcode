// Question: https://leetcode.com/problems/longest-subsequence-with-prime-differences-ii/description/

class LongestSubsequenceWithPrimeDifferencesII {
    public int longestGoodSubsequence(int[] nums) {
        int largest = 0;
        int n = nums.length;
        int result = 0;
        int[] dp = new int[n];
        boolean isTest = false;
        boolean[] isPrime;

        for (int e: nums) {
            largest = Math.max(e, largest);
        }
        isPrime = new boolean[largest + 1];

        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i * i < isPrime.length; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < isPrime.length; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        if (isTest) {
            System.out.println("nums: " + Arrays.toString(nums) + "\nisPrime: " + Arrays.toString(isPrime) + "\n-------------------------------------------------");
        }

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                int absoluteDifferenceBetweenElementsInSubsequence = Math.abs(nums[i] - nums[j]);
                if (isPrime[absoluteDifferenceBetweenElementsInSubsequence]) {
                    dp[i] = Math.max(dp[i], 1 + dp[j]);
                }
            }
            if (isTest) {
                System.out.println(" * ending @ index " + i + " | dp: " + Arrays.toString(dp));
            }

            result = Math.max(dp[i], result);
        }
        if (isTest) {
            System.out.println("-------------------------------------------------\ndp: " + Arrays.toString(dp) + "\nresult: " + result);
        }

        return result;
    }
}
