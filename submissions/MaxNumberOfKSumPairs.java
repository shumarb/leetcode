// Question: https://leetcode.com/problems/max-number-of-k-sum-pairs/description/

class MaxNumberOfKSumPairs {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        boolean isTest = false;
        int left = 0;
        int n = nums.length;
        int result = 0;
        int right = n - 1;

        if (isTest) {
            System.out.println("k: " + k + "\nsorted nums: " + Arrays.toString(nums) + "\n------------------------------------------------------");
        }
        while (left < right) {
            int sum = nums[left] + nums[right];

            if (sum == k) {
                if (isTest) {
                    System.out.println(" * remove pair | indices: [" + left + ", " + right + "] | elements: [" + nums[left] + ", " + nums[right] + "]");
                }

                left++;
                result++;
                right--;

            } else if (sum < k) {
                left++;

            } else {
                right--;
            }
        }
        if (isTest) {
            System.out.println("------------------------------------------------------\nresult: " + result);
        }

        return result;
    }
}
