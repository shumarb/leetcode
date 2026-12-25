// Question: https://leetcode.com/problems/partition-array-into-disjoint-intervals/description/

class PartitionArrayIntoDisjointIntervals {
    public int partitionDisjoint(int[] nums) {
        boolean isTest = false;
        int n = nums.length;
        int[] leftLargest = new int[n];
        int[] rightSmallest = new int[n];

        leftLargest[0] = nums[0];
        rightSmallest[n - 1] = nums[n - 1];
        for (int i = 1; i < n; i++) {
            leftLargest[i] = Math.max(leftLargest[i - 1], nums[i]);
        }
        for (int i = n - 2; i >= 0; i--) {
            rightSmallest[i] = Math.min(rightSmallest[i + 1], nums[i]);
        }
        if (isTest) {
            System.out.println("nums: " + Arrays.toString(nums) + "\nleftLargest: " + Arrays.toString(leftLargest) + "\nrightSmallest: " + Arrays.toString(rightSmallest) + "\n------------------------------------------");
        }

        for (int i = 1; i < n; i++) {
            if (isTest) {
                System.out.println("i: " + i + "\n * left: " + Arrays.toString(Arrays.copyOfRange(leftLargest, 0, i)) + "\n * right: " + Arrays.toString(Arrays.copyOfRange(rightSmallest, i, n)) + "\n");
            }

            if (leftLargest[i - 1] <= rightSmallest[i]) {
                return i;
            }
        }

        return -1;
    }
}
