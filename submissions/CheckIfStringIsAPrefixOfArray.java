// Question: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/description/

class CheckIfStringIsAPrefixOfArray {
    public boolean isPrefixString(String s, String[] words) {
        int index = 0;

        for (String word: words) {
            if (!s.startsWith(word, index)) {
                return false;
            }

            index += word.length();
            if (index == s.length()) {
                return true;
            }
        }

        return false;
    }
}
