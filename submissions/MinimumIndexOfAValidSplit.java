// Question: https://leetcode.com/problems/minimum-index-of-a-valid-split/description/

class MinimumIndexOfAValidSplit {
    public int minimumIndex(List<Integer> nums) {
        Map<Integer, Double> map1 = new HashMap<>();
        Map<Integer, Double> map2 = new HashMap<>();
        boolean isTest = false;
        int n = nums.size();

        for (Integer e: nums) {
            map2.merge(e, 1.0, Double::sum);
        }
        for (int i = 0; i < n - 1; i++) {
            double totalElementsInLeftPartition = i + 1;
            double totalElementsInRightPartition = n - i - 1;
            int e = nums.get(i);

            map1.merge(e, 1.0, Double::sum);
            map2.put(e, map2.get(e) - 1);
            if (map2.get(e) == 0) {
                map2.remove(e);
            }

            double countEInLeftPartition = (double) map1.getOrDefault(e, 0.0);
            double countEInRightPartition = (double) map2.getOrDefault(e, 0.0);
            if (isTest) {
                System.out.println("i: " + i + ", e: " + e + "\n * map1: " + map1 + ", totalElementsInLeftPartition: " + totalElementsInLeftPartition + ", countEInLeftPartition: " + countEInLeftPartition + "\n * map2: " + map2 + ", totalElementsInRightPartition: " + totalElementsInRightPartition + ", countEInRightPartition: " + countEInRightPartition + "\n");
            }

            if (countEInLeftPartition / totalElementsInLeftPartition > 0.5 && countEInRightPartition / totalElementsInRightPartition > 0.5) {
                if (isTest) {
                    System.out.print(" * result: " + i);
                }

                return i;
            }
        }

        return -1;
    }
}
