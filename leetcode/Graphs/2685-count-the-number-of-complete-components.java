class Solution {
    public int countCompleteComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                int[] component = new int[2];

                dfs(i, graph, visited, component);

                int vertices = component[0];
                int edgeCount = component[1] / 2;

                int requiredEdges = vertices * (vertices - 1) / 2;

                if (edgeCount == requiredEdges) {
                    count++;
                }
            }
        }
        return count;
    }

    private void dfs(int node, List<List<Integer>> graph, boolean[] visited, int[] component) {
        visited[node] = true;

        component[0]++;
        component[1] += graph.get(node).size();

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited, component);
            }
        }
    }
}