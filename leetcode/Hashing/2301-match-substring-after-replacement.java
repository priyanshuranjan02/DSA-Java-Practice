class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];

        for (char[] mapping : mappings) {
            canReplace[mapping[0]][mapping[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean valid = true;

            for (int j = 0; j < m; j++) {
                char target = sub.charAt(j);
                char current = s.charAt(i + j);

                if (target != current && !canReplace[target][current]) {
                    valid = false;
                    break;
                }
            }        

            if (valid) {
                return true;
            }
        }

        return false;
    }
}