// Question: leetcode.com/problems/count-hills-and-valleys-in-an-array/description/

class CountHillsAndValleysInAnArray {
    public int countHillValley(int[] nums) {
        boolean isTest = false;
        int[] list = new int[101];
        int index = 0;
        int result = 0;
        int totalElements = nums.length;

        list[index++] = nums[0];
        for (int i = 1; i < totalElements - 1; i++) {
            int e = nums[i];
            if (e != list[index - 1]) {
                list[index++] = e;
            }
        }
        list[index++] = nums[totalElements - 1];
        if (isTest) {
            System.out.println("list: " + Arrays.toString(Arrays.copyOfRange(list, 0, index)));
        }

        if (index <= 2) {
            return 0;
        }

        for (int i = 1; i < index - 1; i++) {
            int e = list[i];
            if (e < list[i - 1] && e < list[i + 1]) {
                if (isTest) {
                    System.out.println(" * valley: " + e);
                }

                result++;
            } else if (e > list[i - 1] && e > list[i + 1]) {
                if (isTest) {
                    System.out.println(" * hill: " + e);
                }

                result++;
            }
        }

        return result;
    }
}
