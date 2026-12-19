// Question: https://leetcode.com/problems/count-good-meals/description/

class CountGoodMeals {
    public int countPairs(int[] deliciousness) {
        Map<Long, Long> map = new HashMap<>();
        Set<String> validPairs = new HashSet<>();
        boolean isTest = false;
        long mod = 1000000007;
        long result = 0;

        for (int e: deliciousness) {
            map.merge((long) e, 1L, Long::sum);
        }
        if (isTest) {
            System.out.println("deliciousness: " + Arrays.toString(deliciousness) + "\n\nmap: " + map + "\n-------------------------------------------------");
        }

        for (int i = 0; i <= 21; i++) {
            long sum = (long) Math.pow(2, i);

            for (long key: map.keySet()) {
                long complement = sum - key;
                String pair = "[" + Math.min(complement, key) + ", " + Math.max(complement, key) + "]";

                if (map.containsKey(complement) && validPairs.add(pair)) {
                    long countComplement = map.get(complement);
                    long countKey = map.get(key);

                    if (key == complement && countKey == 1) {
                        validPairs.remove(pair);
                        continue;
                    }

                    if (isTest) {
                        System.out.println(" * [" + key + ", " + complement + "] -> sum: " + sum);
                    }

                    if (key == complement) {
                        result = result + ((countKey * (countKey - 1)) / 2) % mod;

                    } else {
                        result = result + (countComplement * countKey) % mod;
                    }
                }
            }
        }
        if (isTest) {
            System.out.println("-------------------------------------------------\nvalidPairs: ");
            for (String pair: validPairs) {
                System.out.println(" * " + pair);
            }
            System.out.println("\nresult: " + result);
        }

        return (int) result;
    }
}
