// Question: https://leetcode.com/problems/time-based-key-value-store/description/

class TimeMap {
    private Map<String, List<Pair>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Pair(timestamp, value));
    }

    public String get(String key, int timestamp) {
        String result = "";

        if (map.containsKey(key)) {
            List<Pair> list = map.get(key);
            int left = 0;
            int right = list.size() - 1;

            while (left <= right) {
                int mid = left + (right - left) / 2;
                Pair current = list.get(mid);
                int currentTimestamp = current.timestamp;

                if (currentTimestamp <= timestamp) {
                    result = current.value;
                    left = mid + 1;

                } else {
                    right = mid - 1;
                }
            }
        }

        return result;
    }
}

class Pair {
    String value;
    int timestamp;

    public Pair(int timestamp, String value) {
        this.timestamp = timestamp;
        this.value = value;
    }
}
/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */
