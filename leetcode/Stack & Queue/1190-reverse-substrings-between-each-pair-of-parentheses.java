class Solution {
    public String reverseParentheses(String s) {
        int n = s.length();

        int[] pair = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else if (s.charAt(i) == ')') {
                int j = stack.pop();

                pair[i] = j;
                pair[j] = i;
            }
        }

        StringBuilder result = new StringBuilder();

        int i = 0;
        int direction = 1;

        while (i >= 0 && i < n) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == ')') {
                i = pair[i];
                direction = -direction;
            } else {
                result.append(ch);
            }

            i += direction;
        }

        return result.toString();
    }
}