class Solution {
public:
    bool hasDuplicate(vector<int>& nums) {
        unordered_map<int, int> temp;
        for(const auto i : nums) {
            if(temp[i] == 1) {
                return true;
            }
            temp[i]++;
        }
        return false;
    }
};