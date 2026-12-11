class Solution {
    public int longestSubstring(String s, int k) {
        int n = s.length();
        int answer = 0;

        for (int targetUnique = 1; targetUnique <= 26; targetUnique++) {
            int[] freq = new int[26];

            int left = 0;
            int unique = 0;
            int countAtLeastK = 0;

            for (int right = 0; right < n; right++) {
                int index = s.charAt(right) - 'a';

                if (freq[index] == 0) {
                    unique++;
                }

                freq[index]++;

                if (freq[index] == k) {
                    countAtLeastK++;
                }

                while (unique > targetUnique) {
                    int leftIndex = s.charAt(left) - 'a';

                    if (freq[leftIndex] == k) {
                        countAtLeastK--;
                    }

                    freq[leftIndex]--;

                    if (freq[leftIndex] == 0) {
                        unique--;
                    }

                    left++;
                }

                if (unique == targetUnique &&
                    unique == countAtLeastK) {
                    answer = Math.max(answer, right - left + 1);
                }
            }
        }

        return answer;
    }
}