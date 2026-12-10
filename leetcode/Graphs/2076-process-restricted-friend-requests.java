class Solution {
    int[] parent, rank;

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    void union(int a, int b) {
        a = find(a);
        b = find(b);

        if (a == b) return;

        if (rank[a] < rank[b]) {
            parent[a] = b;
        } else if (rank[a] > rank[b]) {
            parent[b] = a;
        } else {
            parent[b] = a;
            rank[a]++;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0]);
            int v = find(requests[i][1]);

            if (u == v) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] r : restrictions) {
                int a = find(r[0]);
                int b = find(r[1]);

                if ((a == u && b == v) || (a == v && b == u)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(u, v);
                ans[i] = true;
            }
        }

        return ans;
    }
}