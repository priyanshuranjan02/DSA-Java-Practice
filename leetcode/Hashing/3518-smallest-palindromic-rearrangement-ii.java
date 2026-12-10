class Solution {
    private static final long CAP = (long) 2e15;
    
    public String smallestPalindrome(String s, int k) {
        int[] freq = new int[26];
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        int[] half = new int[26];
        int mid = -1;
        int halfLen = 0;

        for (int c = 0; c < 26; c++) {
            if (freq[c] % 2 == 1) {
                mid = c;
            }
            half[c] = freq[c] / 2;
            halfLen += half[c];
        }

        long total = countArrangements(half, halfLen);
        if (k > total) return "";

        StringBuilder firstHalf = new StringBuilder();
        int remaining = halfLen;

        for (int pos = 0; pos < halfLen; pos++) {
            for (int c = 0; c < 26; c++) {
                if (half[c] == 0) continue;
                half[c]--;
                long cnt = countArrangements(half, remaining - 1);
                if (k <= cnt) {
                    firstHalf.append((char) ('a' + c));
                    remaining--;
                    break;
                } else {
                    k -= cnt;
                    half[c]++;
                }
            }
        }

        String left = firstHalf.toString();
        StringBuilder result = new StringBuilder(left);
        if (mid != -1) result.append((char) ('a' + mid));
        result.append(new StringBuilder(left).reverse());
        return result.toString();
    }
    private long countArrangements(int[] cnt, int len) {
        long result = 1;
        int remaining = len;
        for (int c = 0; c < 26; c++) {
            int x = cnt[c];
            for (int i = 1; i <= x; i++) {
                if (result > CAP) { result = CAP + 1; break; }
                long numer = remaining - x + i;
                if (result > CAP / numer + 1) {
                    result = CAP + 1;
                } else {
                    result = result * numer / i;
                }
            }
            remaining -= x;
            if (result > CAP) result = CAP + 1;
        }
        return result;
    }
}