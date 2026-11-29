// Question: https://leetcode.com/problems/find-the-mirror-exception/description/

class FindTheMirrorException {
    public int findMirrorException(int[] nums) {
        boolean[] isPresent = new boolean[101];
        boolean isTest = false;

        for (int e: nums) {
            isPresent[e] = true;
        }
        for (int e: nums) {
            int number = e;
            int reverse = 0;

            while (e > 0) {
                reverse *= 10;
                reverse += e % 10;
                e /= 10;
            }
            if (isTest) {
                System.out.println(" * number: " + number + ", reverse: " + reverse);
            }

            if (!isPresent[reverse]) {
                if (isTest) {
                    System.out.println(" ** mirror exception: " + number);
                }

                return number;
            }
        }

        return -1;
    }
}
