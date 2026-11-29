// Question: leetcode.com/problems/count-hills-and-valleys-in-an-array/description/

class CountHillsAndValleysInAnArray {
    public int countHillValley(int[] nums) {
        List<Integer> list = new ArrayList<>();
        boolean isTest = false;
        int n = nums.length;
        int result = 0;

        list.add(nums[0]);
        for (int i = 1; i < n - 1; i++) {
            int e = nums[i];
            if (e != list.get(list.size() - 1)) {
                list.add(e);
            }
        }
        list.add(nums[n - 1]);
        if (isTest) {
            System.out.println("list: " + list);
        }

        for (int i = 1; i < list.size() - 1; i++) {
            int e = list.get(i);
            if (e > list.get(i - 1) && e > list.get(i + 1)) {
                result++;
            } else if (e < list.get(i - 1) && e < list.get(i + 1)) {
                result++;
            }
        }

        return result;
    }
}
