// Question: https://leetcode.com/problems/count-pairs-with-equal-digit-sum-and-index-gap/description/

class CountPairsWithEqualDigitSumAndIndexGap {
    public long countPairs(int[] nums, int d) {
        int[] count = new int[82];
        int n = nums.length;
        long result = 0;

        for (int j = d; j < n; j++) {
            int i = j - d;

            count[getDigitSum(nums[i])]++;
            result += count[getDigitSum(nums[j])];
        }

        return result;
    }

    private int getDigitSum(int e) {
        int result = 0;

        while (e > 0) {
            result += e % 10;
            e /= 10;
        }

        return result;
    }
}
