// Question: https://leetcode.com/problems/count-good-meals/description/

class CountGoodMeals {
    public int countPairs(int[] deliciousness) {
        Map<Long, Long> map = new HashMap<>();
        boolean isTest = false;
        long mod = 1000000007;
        long result = 0;

        for (long e: deliciousness) {
            map.merge(e, 1L, Long::sum);
        }
        if (isTest) {
            System.out.println("deliciousness: " + Arrays.toString(deliciousness) + "\n\nmap: " + map + "\n-------------------------------------------------");
        }

        for (int i = 0; i <= 21; i++) {
            long sum = 1 << i;

            for (long key: map.keySet()) {
                long complement = sum - key;

                if (key > complement) {
                    continue;
                }

                if (map.containsKey(complement)) {
                    long countComplement = map.get(complement);
                    long countKey = map.get(key);

                    if (key == complement && countKey == 1) {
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
            System.out.println("-------------------------------------------------\nresult: " + result);
        }

        return (int) result;
    }
}
