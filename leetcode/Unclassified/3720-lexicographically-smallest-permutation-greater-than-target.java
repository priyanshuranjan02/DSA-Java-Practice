class Solution {
    public String lexGreaterPermutation(String s, String target) {
        int n = s.length();
        int[] count = new int[26];
        for (char c : s.toCharArray()) count[c - 'a']++;

        for (int i = n - 1; i >= 0; i--) {
            int[] tempCnt = count.clone();
            boolean canMatchPrefix = true;
            for (int j = 0; j < i; j++) {
                char c = target.charAt(j);
                if (tempCnt[c - 'a'] == 0) { canMatchPrefix = false; break; }
                tempCnt[c - 'a']--;
            }
            if (!canMatchPrefix) continue;

            char tChar = target.charAt(i);
            for (int c = tChar - 'a' + 1; c < 26; c++) {
                if (tempCnt[c] > 0) {
                    tempCnt[c]--;
                    StringBuilder sb = new StringBuilder();
                    sb.append(target, 0, i);
                    sb.append((char) ('a' + c));
                    for (int k = 0; k < 26; k++) {
                        for (int t = 0; t < tempCnt[k]; t++) sb.append((char) ('a' + k));
                    }
                    return sb.toString();
                }
            }
        }

        return "";
    }
}