class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            sb.append(word);

            if (sb.length() > s.length()) {
                return false;
            }

            if (!s.startsWith(sb.toString())) {
                return false;
            }

            if (sb.length() == s.length()) {
                return true;
            }
        }

        return false;
    }
}