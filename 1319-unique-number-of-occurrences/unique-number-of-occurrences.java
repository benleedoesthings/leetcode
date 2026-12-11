class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        HashSet<Integer> allFreqs = new HashSet<>();
        for (int val : freq.values()) {
            if (allFreqs.contains(val)) {
                return false;
            }
            allFreqs.add(val);
        }
        return true;
    }
}