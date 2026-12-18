class TimeMap {
    private Map<String, TreeMap<Integer, String>> keystore;

    public TimeMap() {
        keystore = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        keystore.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
    }
    
    public String get(String key, int timestamp) {
        if(!keystore.containsKey(key)) return "";

        TreeMap<Integer, String> timestamps = keystore.get(key);
        Map.Entry<Integer, String> entry = timestamps.floorEntry(timestamp);
        return entry == null ? "" : entry.getValue();
    }
}
