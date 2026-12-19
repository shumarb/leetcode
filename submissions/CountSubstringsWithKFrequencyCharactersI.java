// Question: https://leetcode.com/problems/count-substrings-with-k-frequency-characters-i/description/

class CountSubstringsWithKFrequencyCharactersI {
    public int numberOfSubstrings(String s, int k) {
        boolean isTest = false;
        char[] letters = s.toCharArray();
        int[] count = new int[26];
        int left = 0;
        int result = 0;

        if (isTest) {
            System.out.println("k: " + k + "\ns: " + s + "\n--------------------------------------");
        }
        for (int right = 0; right < letters.length; right++) {
            char incoming = letters[right];
            count[incoming - 'a']++;

            while (count[incoming - 'a'] == k) {
                count[letters[left++] - 'a']--;
            }
            if (isTest) {
                System.out.println(" * indices: [" + left + ", " + right + "] | substring: " + s.substring(left, right + 1));
            }

            result += left;
        }
        if (isTest) {
            System.out.println("--------------------------------------\nresult: " + result);
        }

        return result;
    }
}
