class Solution {
    private List<List<String>> result = new ArrayList<>();
    private List<String> current = new ArrayList<>();
    private boolean[][] palindrome;

    public List<List<String>> partition(String s) {
        int n = s.length();

        palindrome = new boolean[n][n];

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i <= 2 || palindrome[i + 1][j - 1])) {
                    palindrome[i][j] = true;
                }
            }
        }

        backtrack(s, 0);

        return result;
    }

    private void backtrack(String s, int start) {
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int end = start; end < s.length(); end++) {
            if (!palindrome[start][end]) {
                continue;
            }

            current.add(s.substring(start, end + 1));

            backtrack(s, end + 1);

            current.remove(current.size() - 1);
        }
    }
}