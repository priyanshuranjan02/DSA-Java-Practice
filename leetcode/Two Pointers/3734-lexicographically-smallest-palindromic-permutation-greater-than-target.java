class Solution {
    public String lexPalindromicPermutation(String s, String target) {

        int n = s.length();
        int half = n / 2;

        // Count characters in s
        int[] count = new int[26];

        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        // A palindrome can have at most one character
        // with an odd frequency.
        int odd = 0;
        char middle = 0;

        for (int i = 0; i < 26; i++) {
            if (count[i] % 2 == 1) {
                odd++;
                middle = (char) ('a' + i);
            }
        }

        if (odd > 1) {
            return "";
        }

        // Characters available for the left half
        int[] halfCount = new int[26];

        for (int i = 0; i < 26; i++) {
            halfCount[i] = count[i] / 2;
        }

        /*
         * First check whether we can make a palindrome
         * whose left half is exactly target's left half.
         */
        int[] remaining = halfCount.clone();
        boolean possible = true;

        for (int i = 0; i < half; i++) {

            int c = target.charAt(i) - 'a';

            if (remaining[c] == 0) {
                possible = false;
                break;
            }

            remaining[c]--;
        }

        if (possible) {

            String left = target.substring(0, half);

            String candidate = makePalindrome(
                left,
                middle,
                n
            );

            // IMPORTANT:
            // It must be STRICTLY greater.
            if (candidate.compareTo(target) > 0) {
                return candidate;
            }
        }

        /*
         * The exact target left-half doesn't work.
         *
         * Find the rightmost position where we can
         * increase target[i].
         */
        for (int pos = half - 1; pos >= 0; pos--) {

            remaining = halfCount.clone();

            // Match target[0 ... pos-1]
            boolean ok = true;

            for (int i = 0; i < pos; i++) {

                int c = target.charAt(i) - 'a';

                if (remaining[c] == 0) {
                    ok = false;
                    break;
                }

                remaining[c]--;
            }

            if (!ok) {
                continue;
            }

            int current = target.charAt(pos) - 'a';

            // Choose the smallest character greater than target[pos]
            for (int c = current + 1; c < 26; c++) {

                if (remaining[c] == 0) {
                    continue;
                }

                remaining[c]--;

                StringBuilder left = new StringBuilder();

                // Equal prefix
                left.append(target, 0, pos);

                // First greater character
                left.append((char) ('a' + c));

                // Smallest possible suffix
                for (int x = 0; x < 26; x++) {

                    while (remaining[x] > 0) {
                        left.append((char) ('a' + x));
                        remaining[x]--;
                    }
                }

                return makePalindrome(
                    left.toString(),
                    middle,
                    n
                );
            }
        }

        return "";
    }

    private String makePalindrome(
        String left,
        char middle,
        int n
    ) {

        StringBuilder result = new StringBuilder();

        result.append(left);

        if (n % 2 == 1) {
            result.append(middle);
        }

        for (int i = left.length() - 1; i >= 0; i--) {
            result.append(left.charAt(i));
        }

        return result.toString();
    }
}