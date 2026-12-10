class Solution {
    public int findMaxPathScore(int[][] edges, boolean[] online, long k) {
        int n = online.length;

        List<int[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        int minCost = Integer.MAX_VALUE;
        int maxCost = 0;

        for (int[] edge : edges) {
            graph[edge[0]].add(new int[]{edge[1], edge[2]});
            minCost = Math.min(minCost, edge[2]);
            maxCost = Math.max(maxCost, edge[2]);
        }

        int ans = -1;
        int left = minCost;
        int right = maxCost;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (check(graph, online, k, mid)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    private boolean check(List<int[]>[] graph, boolean[] online, long k, int limit) {
        int n = graph.length;

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[1]));

        // dist[0] = 0;
        pq.offer(new long[]{0, 0});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();

            int u = (int) cur[0];
            long d = cur[1];

            if (d > dist[u]) continue;

            if (u == n - 1) {
                return d <= k;
            }

            for (int[] e : graph[u]) {
                int v = e[0];
                int w = e[1];

                if (w < limit) continue;

                if (v != n - 1 && !online[v]) continue;

                long nd = d + w;

                if (nd < dist[v] && nd <= k) {
                    dist[v] = nd;
                    pq.offer(new long[]{v, nd});
                }
            }
        }
        return false;
    }
}