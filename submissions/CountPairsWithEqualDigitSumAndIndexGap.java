// Question: https://leetcode.com/problems/count-pairs-with-equal-digit-sum-and-index-gap/description/

class CountPairsWithEqualDigitSumAndIndexGap {
    public long countPairs(int[] nums, int d) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        boolean isTest = false;
        int n = nums.length;
        int[] digitSum = new int[n];
        long result = 0;

        for (int i = 0; i < n; i++) {
            int e = nums[i];
            int sum = 0;

            while (e > 0) {
                sum += e % 10;
                e /= 10;
            }

            digitSum[i] = sum;
        }
        for (int i = 0; i < n; i++) {
            int key = digitSum[i];
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(i);
        }
        if (isTest) {
            System.out.println("d: " + d + "\n\nnums: " + Arrays.toString(nums) + "\n\ndigitSum: " + Arrays.toString(digitSum) + "\n\nmap: ");
        }
        for (List<Integer> indices: map.values()) {
            int k = indices.size();

            for (int i = 0; i < k; i++) {
                int target = indices.get(i) + d;

                int indexLimit = Collections.binarySearch(indices, target);

                if (indexLimit < 0) {
                    indexLimit = -indexLimit - 1;
                }

                result += k - indexLimit;
            }
        }
        if (isTest) {
            System.out.println("-------------------------------------------------------------------\nresult: " + result);
        }

        return result;
    }
}
