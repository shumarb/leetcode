// Question: https://leetcode.com/problems/longest-subsequence-with-limited-sum/description/

class LongestSubsequenceWithLimitedSum {
    public int[] answerQueries(int[] nums, int[] queries) {
        boolean isTest = false;
        int n = nums.length;
        int q = queries.length;
        int[] result = new int[q];

        Arrays.sort(nums);
        for (int i = 1; i < n; i++) {
            nums[i] += nums[i - 1];
        }
        if (isTest) {
            System.out.println("sorted nums + prefix: " + Arrays.toString(nums));
            System.out.println("------------------------------------");
        }

        for (int i = 0; i < q; i++) {
            int index = -1;
            int left = 0;
            int key = queries[i];
            int right = n - 1;

            while (left <= right) {
                int mid = left + (right - left) / 2;

                if (nums[mid] <= key) {
                    index = mid;
                    left = mid + 1;

                } else {
                    right = mid - 1;
                }
            }
            if (isTest) {
                System.out.println(" * key: " + key + ", index of number <= " + key + ": " + index);
            }

            result[i] = index + 1;
        }
        if (isTest) {
            System.out.println("------------------------------------\nresult: " + Arrays.toString(result));
        }

        return result;
    }
}
