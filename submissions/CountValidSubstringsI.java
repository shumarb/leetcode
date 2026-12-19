// Question: https://leetcode.com/problems/count-valid-substrings-i/description/

class CountValidSubstringsI {
    public long countValidSubstrings(String s) {
        boolean isTest = false;
        char[] letters = s.toCharArray();
        int left = 0;
        int n = letters.length;
        long result = 0;

        if (isTest) {
            System.out.println("s: " + s + "\n----------------------------------------------------------------");
        }

        if (n == 1) {
            return 1;

        } else if (n == 2) {
            // 1. all valid substrings are 1 letter each and s.
            return 3;
        }

        for (int right = 0; right < s.length(); right++) {
            if (right >= 2 && letters[right - 2] == 'a' && letters[right - 1] == 'b' && letters[right] == 'c') {
                left = right - 1;
            }

            int additionalSubstrings = right - left + 1;
            result += additionalSubstrings;
            if (isTest) {
                System.out.println(" * indices: [" + left + ", " + right + "] | additional substrings: " + additionalSubstrings + " | window: " + s.substring(left, right + 1));
            }
        }
        if (isTest) {
            System.out.println("----------------------------------------------------------------\nresult: " + result);
        }

        return result;
    }
}
