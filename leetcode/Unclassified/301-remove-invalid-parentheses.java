class Solution {
    private Set<String> result = new HashSet<>();
    private int minRemove;

    public List<String> removeInvalidParentheses(String s) {
        int leftRemove = 0;
        int rightRemove = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                leftRemove++;
            } else if (ch == ')') {
                if (leftRemove > 0) {
                    leftRemove--;
                } else {
                    rightRemove++;
                }
            }
        }

        minRemove = leftRemove + rightRemove;
        dfs(s, 0, 0, 0, new StringBuilder());

        return new ArrayList<>(result);
    }

    private void dfs(
            String s,
            int index,
            int balance,
            int removed,
            StringBuilder current) {

        if (balance < 0) {
            return;
        }

        if (removed > minRemove) {
            return;
        }

        if (index == s.length()) {
            if (balance == 0 && removed == minRemove) {
                result.add(current.toString());
            }
            return;
        }

        char ch = s.charAt(index);

        if (ch == '(' || ch == ')') {
            dfs(
                s,
                index + 1,
                balance,
                removed + 1,
                current
            );

            current.append(ch);

            if (ch == '(') {
                dfs(
                    s,
                    index + 1,
                    balance + 1,
                    removed,
                    current
                );
            } else {
                dfs(
                    s,
                    index + 1,
                    balance - 1,
                    removed,
                    current
                );
            }

            current.deleteCharAt(current.length() - 1);

        } else {
            current.append(ch);

            dfs(
                s,
                index + 1,
                balance,
                removed,
                current
            );

            current.deleteCharAt(current.length() - 1);
        }
    }
}