// Question: https://leetcode.com/problems/n-th-tribonacci-number/description/

class NthTribonacciNumber {
    public int tribonacci(int n) {
        boolean isTest = false;
        int current = 2;
        int first = 0;
        int second = 1;
        int third = 1;

        if (n <= 2) {
            return n == 0 ? 0 : 1;
        }

        while (current < n) {
            if (isTest) {
                System.out.println(" * current iteration: " + current + " | first: " + first + ", second: " + second + ", third: " + third);
            }
            int sum = first + second + third;
            first = second;
            second = third;
            third = sum;
            current++;
        }

        return third;
    }
}
