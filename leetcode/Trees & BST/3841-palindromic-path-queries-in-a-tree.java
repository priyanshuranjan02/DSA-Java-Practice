import java.util.*;

class Solution {
    private int n, LOG, timer;
    private int[][] up;
    private int[] depth, tin, tout, order;
    private int[] bit;
    private char[] chars;
    private List<Integer>[] adj;

    public List<Boolean> palindromePath(int n, int[][] edges, String s, String[] queries) {
        this.n = n;
        chars = s.toCharArray();

        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int[] e : edges) {
            adj[e[0]].add(e[1]);
            adj[e[1]].add(e[0]);
        }

        LOG = 1;
        while ((1 << LOG) <= n) {
            LOG++;
        }

        up = new int[LOG][n];
        depth = new int[n];
        tin = new int[n];
        tout = new int[n];
        order = new int[n];

        buildEulerAndLifting();

        bit = new int[n + 2];

        // Initialize root-to-node character masks.
        for (int v = 0; v < n; v++) {
            rangeXor(tin[v], tout[v], mask(chars[v]));
        }

        List<Boolean> result = new ArrayList<>();

        for (String q : queries) {
            String[] parts = q.split(" ");

            if (parts[0].equals("update")) {
                int u = Integer.parseInt(parts[1]);
                char c = parts[2].charAt(0);

                int delta = mask(chars[u]) ^ mask(c);
                rangeXor(tin[u], tout[u], delta);
                chars[u] = c;
            } else {
                int u = Integer.parseInt(parts[1]);
                int v = Integer.parseInt(parts[2]);

                int w = lca(u, v);

                int pathMask = prefixXor(tin[u])
                             ^ prefixXor(tin[v])
                             ^ mask(chars[w]);

                result.add((pathMask & (pathMask - 1)) == 0);
            }
        }

        return result;
    }

    private int mask(char c) {
        return 1 << (c - 'a');
    }

    private void buildEulerAndLifting() {
        int[] parent = new int[n];
        Arrays.fill(parent, -1);

        int[] nodeStack = new int[n];
        int[] iter = new int[n];
        int top = 0;

        nodeStack[top++] = 0;
        parent[0] = 0;

        while (top > 0) {
            int u = nodeStack[top - 1];

            if (iter[u] == 0) {
                tin[u] = timer;
                order[timer++] = u;
                up[0][u] = parent[u];
                for (int j = 1; j < LOG; j++) {
                    up[j][u] = up[j - 1][up[j - 1][u]];
                }
            }

            if (iter[u] < adj[u].size()) {
                int v = adj[u].get(iter[u]++);
                if (v == parent[u]) continue;

                parent[v] = u;
                depth[v] = depth[u] + 1;
                nodeStack[top++] = v;
            } else {
                tout[u] = timer - 1;
                top--;
            }
        }
    }

    private int lca(int u, int v) {
        if (depth[u] < depth[v]) {
            int t = u;
            u = v;
            v = t;
        }

        int diff = depth[u] - depth[v];
        for (int j = 0; j < LOG; j++) {
            if ((diff & (1 << j)) != 0) {
                u = up[j][u];
            }
        }

        if (u == v) return u;

        for (int j = LOG - 1; j >= 0; j--) {
            if (up[j][u] != up[j][v]) {
                u = up[j][u];
                v = up[j][v];
            }
        }

        return up[0][u];
    }

    private void rangeXor(int l, int r, int val) {
        add(l + 1, val);
        add(r + 2, val);
    }

    private void add(int i, int val) {
        while (i < bit.length) {
            bit[i] ^= val;
            i += i & -i;
        }
    }

    private int prefixXor(int pos) {
        int result = 0;
        int i = pos + 1;

        while (i > 0) {
            result ^= bit[i];
            i -= i & -i;
        }

        return result;
    }
}