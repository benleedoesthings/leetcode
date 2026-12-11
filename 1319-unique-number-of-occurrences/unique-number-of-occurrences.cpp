class Solution {
public:
    bool uniqueOccurrences(vector<int>& arr) {
        unordered_map<int, int> freq;
        for (int num : arr) {
            // Default is 0
            freq[num] = freq[num] + 1;
        }
        unordered_set<int> freq_set;
        for (const auto& entry : freq) {
            if (freq_set.count(entry.second) > 0) {
                return false;
            }
            freq_set.insert(entry.second);
        }
        return true;
    }
};