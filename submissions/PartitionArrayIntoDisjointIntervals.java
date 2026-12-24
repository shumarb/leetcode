// Question: https://leetcode.com/problems/partition-array-into-disjoint-intervals/description/

class PartitionArrayIntoDisjointIntervals {
    public int partitionDisjoint(int[] nums) {
        TreeMap<Integer, Integer> left = new TreeMap<>();
        TreeMap<Integer, Integer> right = new TreeMap<>();
        boolean isTest = false;

        if (isTest) {
            System.out.println("nums: " + Arrays.toString(nums) + "\n------------------------------------");
        }
        for (int e: nums) {
            right.merge(e, 1, Integer::sum);
        }
        for (int i = 0; i < nums.length - 1; i++) {
            int current = nums[i];
            left.merge(current, 1, Integer::sum);
            if (right.get(current) == 1) {
                right.remove(current);
            } else {
                right.put(current, right.get(current) - 1);
            }

            int largestInLeft = left.lastKey();
            int smallestInRight = right.firstKey();
            if (isTest) {
                System.out.println("i: " + i + ", current: " + current + "\n * left: " + left + ", largestInLeft: " + largestInLeft + "\n * right: " + right + ", smallestInRight: " + smallestInRight + "\n");
            }

            if (largestInLeft <= smallestInRight) {
                if (isTest) {
                    System.out.print(" ** valid index | total elements: " + (i + 1));
                }

                return i + 1;
            }
        }

        return -1;
    }
}
