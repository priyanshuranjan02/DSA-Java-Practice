import java.util.*;

class Solution {
    private TreeSet<String> set = new TreeSet<>();

    public List<String> braceExpansionII(String expression) {
        dfs(expression);
        return new ArrayList<>(set);
    }

    private void dfs(String expression) {
        int close = expression.indexOf('}');

        if (close == -1) {
            set.add(expression);
            return;
        }

        int open = expression.lastIndexOf('{', close);

        String prefix = expression.substring(0, open);
        String suffix = expression.substring(close + 1);

        String inside = expression.substring(open + 1, close);

        for (String option : inside.split(",")) {
            dfs(prefix + option + suffix);
        }
    }
}