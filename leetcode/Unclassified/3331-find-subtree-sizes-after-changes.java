import java.util.*;

class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;

        List<Integer>[] tree = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            tree[i] = new ArrayList<>();
        }

        for (int i = 1; i < n; i++) {
            tree[parent[i]].add(i);
        }

        int[] newParent = parent.clone();
        int[] last = new int[26];
        int[] previous = new int[n];
        int[] order = new int[n];

        Arrays.fill(last, -1);

        int[] stackNode = new int[2 * n];
        boolean[] stackExit = new boolean[2 * n];

        int top = 0;
        int idx = 0;

        stackNode[top] = 0;
        stackExit[top++] = false;

        while (top > 0) {
            top--;

            int u = stackNode[top];
            boolean exit = stackExit[top];

            int c = s.charAt(u) - 'a';

            if (exit) {
                last[c] = previous[u];
            } else {
                previous[u] = last[c];

                if (last[c] != -1) {
                    newParent[u] = last[c];
                }

                last[c] = u;

                order[idx++] = u;

                stackNode[top] = u;
                stackExit[top++] = true;

                for (int i = tree[u].size() - 1; i >= 0; i--) {
                    stackNode[top] = tree[u].get(i);
                    stackExit[top++] = false;
                }
            }
        }

        int[] ans = new int[n];
        Arrays.fill(ans, 1);

        for (int i = n - 1; i >= 1; i--) {
            int u = order[i];
            ans[newParent[u]] += ans[u];
        }

        return ans;
    }
}