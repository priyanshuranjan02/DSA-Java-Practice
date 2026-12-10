class Solution {
    public int maxProduct(String[] words) {
        int n = words.length;
        int[] masks = new int[n];

        // Build bitmask for every word
        for (int i = 0; i < n; i++) {
            for (char ch : words[i].toCharArray()) {
                masks[i] |= (1 << (ch - 'a'));
            }
        }

        int maxProduct = 0;

        // Compare every pair of words
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                if ((masks[i] & masks[j]) == 0) {
                    maxProduct = Math.max(
                        maxProduct,
                        words[i].length() * words[j].length()
                    );
                }
            }
        }

        return maxProduct;
    }
}