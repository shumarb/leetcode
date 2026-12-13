// Question: https://leetcode.com/problems/replace-all-digits-with-characters/description/

class ReplaceAllDigitsWithCharacters {
    public String replaceDigits(String s) {
        boolean isTest = false;
        char[] letters = s.toCharArray();

        if (isTest) {
            System.out.println("before: " + Arrays.toString(letters) + "\n-----------------------------------");
        }
        for (int i = 1; i < letters.length; i += 2) {
            char c = letters[i - 1];
            int digit = letters[i] - '0';
            if (isTest) {
                System.out.println(" * i: " + i + ", c: " + c + ", digit: " + digit);
            }
            letters[i] = (char) (c + digit);
        }

        if (isTest) {
            System.out.println("-----------------------------------\nafter:  " + Arrays.toString(letters));
        }

        return new String(letters);
    }
}
