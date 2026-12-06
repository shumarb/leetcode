// Question: https://leetcode.com/problems/k-step-array-simulation/description/

class KStepArraySimulation {
    public int[] simulateArray(int[] nums, int k) {
        boolean isTest = false;
        int[] updated = null;
        int n = nums.length;

        if (isTest) {
            System.out.println("k: " + k + "\ninitial, nums: " + Arrays.toString(nums) + "\n------------------------------------------------");
        }
        while (k > 0) {
            if (isTest) {
                System.out.println("k: " + k + "\n * before, nums: " + Arrays.toString(nums));
            }

            updated = new int[n];

            for (int i = 0; i < n; i++) {
                int changeLeft = 0;
                int changeRight = 0;

                if (i > 0 && nums[i] > nums[i - 1]) {
                    changeLeft = 1;
                }
                if (i < n - 1 && nums[i] <= nums[i + 1]) {
                    changeRight = -1;
                }
                if (isTest) {
                    System.out.println("\n  ** i: " + i + " | e: " + nums[i] + " | changeLeft: " + changeLeft + " | changeRight: " + changeRight);
                }

                updated[i] = nums[i] + changeLeft + changeRight;
            }

            nums = updated;
            k--;
            if (isTest) {
                System.out.println("\n * after, nums: " + Arrays.toString(nums) + "\n------------------------------------------------");
            }
        }
        if (isTest) {
            System.out.println("final update: " + Arrays.toString(updated));
        }

        return updated;
    }
}
