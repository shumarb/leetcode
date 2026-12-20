// Question: https://leetcode.com/problems/sum-of-subarray-extremum-ratios-i/description/

class SumOfSubarrayExtremumRatiosI {
    public double extremumRatioSum(int[] nums) {
        boolean isTest = false;
        double result = 0;
        int n = nums.length;

        if (n == 1) {
            return 1.0;
        }

        if (isTest) {
            System.out.println("nums: " + Arrays.toString(nums) + "\n-----------------------------------------------------------");
        }
        for (int i = 0; i < n; i++) {
            double maximum = Double.MIN_VALUE;
            double minimum = Double.MAX_VALUE;

            for (int j = i; j < n; j++) {
                double current = (double) nums[j];
                maximum = Math.max(current, maximum);
                minimum = Math.min(current, minimum);

                if (isTest) {
                    System.out.println(" * i: [" + i + ", " + j + "] | maximum: " + maximum + " | minimum: " + minimum + " | subarray: " + Arrays.toString(Arrays.copyOfRange(nums, i, j + 1)));
                }
                result += maximum / minimum;
            }
        }
        if (isTest) {
            System.out.println("-----------------------------------------------------------\nresult: " + result);
        }

        return result;
    }
}
