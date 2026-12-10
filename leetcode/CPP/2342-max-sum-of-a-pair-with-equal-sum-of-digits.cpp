#include <vector>
#include <unordered_map>
#include <iostream>
using namespace std;

class Solution {
public:
    int digitSum(int num) {
        int sum = 0;
        while(num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
    int maximumSum(vector<int>& nums) {
        unordered_map<int, int> maxNum;
        int maxPairSum = -1;

        for(int num : nums) {
            int sum = digitSum(num);

            if(maxNum.find(sum) != maxNum.end()) {
                maxPairSum = max(maxPairSum, maxNum[sum] + num);
            }
            maxNum[sum] = max(maxNum[sum], num);
        }
        return maxPairSum;
    }
};
