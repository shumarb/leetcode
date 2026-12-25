// Question: https://leetcode.com/problems/array-of-doubled-pairs/description/

class ArrayOfDoubledPairs {
    public boolean canReorderDoubled(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        boolean isTest = false;

        sort(arr);
        for (int e: arr) {
            map.merge(e, 1, Integer::sum);
        }
        if (isTest) {
            System.out.println("sorted arr: " + Arrays.toString(arr) + "\nmap: " + map + "\n------------------------------------");
        }
        for (int e: arr) {
            // 1. All copies of element are part of valid pairs formed so far.
            if (map.get(e) == 0) {
                continue;
            }

            // 2. No valid pair for odd negative number whose complement is half itself (eg: -5's complement is -2.5 not -2).
            if (e < 0 && e % 2 != 0) {
                return false;
            }

            // 3. Find e-complement pairs such that complement >= e.
            int complement = e > 0 ? e * 2 : e / 2;
            if (isTest) {
                System.out.println("e: " + e + ", complement: " + complement + "\n * before: " + map);
            }

            if (map.getOrDefault(complement, 0) == 0) {
                if (isTest) {
                    System.out.println(" ** invalid");
                }

                return false;
            }

            map.put(complement, map.get(complement) - 1);
            map.put(e, map.get(e) - 1);
            if (isTest) {
                System.out.println(" * after: " + map + "\n");
            }
        }
        if (isTest) {
            System.out.println("\n------------------------------------\nmap: " + map);
        }

        return true;
    }

    private void sort(int[] arr) {
        int[] count = new int[200001];
        int j = 0;
        int offset = 100000;

        for (int e: arr) {
            count[e + offset]++;
        }
        for (int i = 0; i < count.length; i++) {
            while (count[i]-- > 0) {
                arr[j++] = i - offset;
            }
        }
    }
}
