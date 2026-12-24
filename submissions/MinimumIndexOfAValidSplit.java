// Question: https://leetcode.com/problems/minimum-index-of-a-valid-split/description/

class MinimumIndexOfAValidSplit {
    public int minimumIndex(List<Integer> nums) {
        Map<Integer, Integer> map1 = new HashMap<>();
        Map<Integer, Integer> map2 = new HashMap<>();
        boolean isTest = false;
        int n = nums.size();

        if (n == 1) {
            return -1;
        }

        for (Integer e: nums) {
            map2.merge(e, 1, Integer::sum);
        }
        for (int i = 0; i < n - 1; i++) {
            int e = nums.get(i);
            int totalElementsInLeftPartition = i + 1;
            int totalElementsInRightPartition = n - i - 1;

            map1.merge(e, 1, Integer::sum);

            if (map2.get(e) == 1) {
                map2.remove(e);

            } else {
                map2.put(e, map2.get(e) - 1);
            }

            int countEInLeftPartition = map1.getOrDefault(e, 0);
            int countEInRightPartition = map2.getOrDefault(e, 0);
            if (isTest) {
                System.out.println("i: " + i + ", e: " + e + "\n * map1: " + map1 + ", totalElementsInLeftPartition: " + totalElementsInLeftPartition + ", countEInLeftPartition: " + countEInLeftPartition + "\n * map2: " + map2 + ", totalElementsInRightPartition: " + totalElementsInRightPartition + ", countEInRightPartition: " + countEInRightPartition + "\n");
            }

            if (2 * countEInLeftPartition > totalElementsInLeftPartition && 2 * countEInRightPartition > totalElementsInRightPartition) {
                if (isTest) {
                    System.out.print(" * result: " + i);
                }

                return i;
            }
        }

        return -1;
    }
}
