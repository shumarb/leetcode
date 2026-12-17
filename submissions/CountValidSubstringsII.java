// Question: https://leetcode.com/problems/count-valid-substrings-i/description/

class CountValidSubstrings class Solution {
    public long countValidSubstrings(String s) {
        boolean isTest = false;
        char[] letters = s.toCharArray();
        int lastAIndex = -1;
        int lastABIndex = -1;
        int left = 0;
        int n = letters.length;
        long result = 0;

        if (n == 1) {
            return n;

        } else if (n == 2) {
            // 1. all valid substrings are 1 of each letter and s itself.
            return 3;
        }

        if (isTest) {
            System.out.println("s: " + s + "\n-------------------------------------------------------------------------");
        }
        for (int right = 0; right < n; right++) {
            char c = letters[right];

            if (c == 'a') {
                lastAIndex = right;

            } else if (c == 'b' && lastAIndex != -1) {
                lastABIndex = lastAIndex;

            } else if (c == 'c' && lastABIndex != -1) {
                // 2. lastABIndex + 1 means removing a from ab in window [left, right], hence ensuring no abc subsequence in this window.
                left = Math.max(left, lastABIndex + 1);
            }

            int countValidSubstrings = right - left + 1;
            if (isTest) {
                System.out.println(" * indices: [" + left + ", " + right + "] | number of additional substrings: " + countValidSubstrings + " | substring: " + s.substring(left, right + 1));
            }

            result += countValidSubstrings;
        }
        if (isTest) {
            System.out.println("-------------------------------------------------------------------------\nresult: " + result);
        }

        return result;
    }
}
