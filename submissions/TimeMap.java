// Question: https://leetcode.com/problems/time-based-key-value-store/description/

class TimeMap {
    private Map<String, TreeMap<Integer, String>> map;
    private boolean isTest;

    public TimeMap() {
        isTest = false;
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        if (isTest) {
            System.out.println("set | key: " + value + ", timestamp: " + timestamp);
            print("\nbefore, map:");
        }

        map.putIfAbsent(key, new TreeMap<Integer, String>());
        map.get(key).put(timestamp, value);

        if (isTest) {
            print("\nafter, map:");
            System.out.println("--------------------------------------------");
        }
    }

    public String get(String key, int timestamp) {
        String result = "";

        if (isTest) {
            System.out.println("get | key: " + key + ", timestamp: " + timestamp);
            print("\nmap:");
        }
        if (map.containsKey(key)) {
            TreeMap<Integer, String> subMap = map.get(key);
            Integer largestKeyValue = subMap.floorKey(timestamp);

            if (isTest) {
                System.out.println("\n * subMap: " + subMap + "\n * largestKeyValue: " + largestKeyValue);
            }

            if (largestKeyValue != null) {
                result = subMap.get(largestKeyValue);
            }
        }
        if (isTest) {
            System.out.println("\nresult: " + result + "\n--------------------------------------------");
        }

        return result;
    }

    private void print(String s) {
        System.out.println(s);
        for (String key: map.keySet()) {
            System.out.println(" * key: " + key);
            TreeMap<Integer, String> subMap = map.get(key);
            for (Integer k: subMap.keySet()) {
                System.out.println(" ** k: " + k + ", v: " + subMap.get(k));
            }
        }
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */
