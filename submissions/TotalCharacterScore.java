// Question: https://leetcode.com/problems/total-character-score/description/

class TotalCharacterScore {
    public int calculateScore(String word, String chars, int[] limits) {
        boolean isTest = false;
        char[] cLetters = chars.toCharArray();
        int[] map = new int[26];
        int result = 0;

        for (int i = 0; i < limits.length; i++) {
            char letter = cLetters[i];
            map[letter - 'a'] = limits[i];
        }
        if (isTest) {
            System.out.println("word: " + word + "\nbefore, map: " + Arrays.toString(map) + "\n");
        }
        for (char c: word.toCharArray()) {
            if (map[c - 'a'] > 0) {
                if (isTest) {
                    System.out.println(" * c: " + c + ", add 1 point");
                }
                map[c - 'a']--;
                result++;
            }
        }
        if (isTest) {
            System.out.println("\nafter, map:  " + Arrays.toString(map) + "\nresult: " + result);
        }

        return result;
    }
}
