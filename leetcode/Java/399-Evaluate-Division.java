import java.util.*;

class Solution {
    private Map<String, Map<String, Double>> graph;

    public double[] calcEquation(
            List<List<String>> equations,
            double[] values,
            List<List<String>> queries) {

        graph = new HashMap<>();

        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            double value = values[i];

            graph.putIfAbsent(a, new HashMap<>());
            graph.putIfAbsent(b, new HashMap<>());

            graph.get(a).put(b, value);
            graph.get(b).put(a, 1.0 / value);
        }

        double[] result = new double[queries.size()];

        for (int i = 0; i < queries.size(); i++) {
            String start = queries.get(i).get(0);
            String end = queries.get(i).get(1);

            if (!graph.containsKey(start) || !graph.containsKey(end)) {
                result[i] = -1.0;
            } else if (start.equals(end)) {
                result[i] = 1.0;
            } else {
                result[i] = dfs(start, end, 1.0, new HashSet<>());
            }
        }

        return result;
    }

    private double dfs(String current, String target,
                       double product, Set<String> visited) {

        if (current.equals(target)) {
            return product;
        }

        visited.add(current);

        for (Map.Entry<String, Double> edge :
                graph.get(current).entrySet()) {

            String next = edge.getKey();

            if (!visited.contains(next)) {
                double result = dfs(
                    next, target, product * edge.getValue(), visited
                );

                if (result != -1.0) {
                    return result;
                }
            }
        }

        return -1.0;
    }
}