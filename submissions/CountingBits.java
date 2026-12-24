// Question: https://leetcode.com/problems/counting-bits/description/

class CountingBits {
    public int[] countBits(int n) {
        int[] result = new int[n + 1];

        for (int i = 1; i < result.length; i++) {
            int current = i;
            int total1s = 0;

            while (current > 0) {
                if (current % 2 == 1) {
                    total1s++;
                }
                current /= 2;
            }

            result[i] = total1s;
        }

        return result;
    }
}
