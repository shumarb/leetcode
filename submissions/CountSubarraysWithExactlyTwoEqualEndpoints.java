// Question: https://leetcode.com/problems/count-subarrays-with-exactly-two-equal-endpoints/description/

class CountSubarraysWithExactlyTwoEqualEndpoints {
    public int countSubarrays(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int result = 0;

        for (int e: nums) {
            if (map.containsKey(e)) {
                result++;
            }

            map.merge(e, 1, Integer::sum);
        }

        return result;
    }
}
