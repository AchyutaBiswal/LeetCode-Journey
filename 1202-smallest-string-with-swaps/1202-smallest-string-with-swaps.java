
class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        // Create adjacency list
        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Build graph
        for (List<Integer> pair : pairs) {

            int u = pair.get(0);
            int v = pair.get(1);

            graph[u].add(v);
            graph[v].add(u);
        }

        boolean[] visited = new boolean[n];

        char[] result = s.toCharArray();

        // Find connected components
        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                List<Integer> indices = new ArrayList<>();
                List<Character> chars = new ArrayList<>();

                dfs(i, graph, visited, indices);

                // Collect characters
                for (int index : indices) {
                    chars.add(s.charAt(index));
                }

                // Sort characters
                Collections.sort(chars);

                // Sort indices
                Collections.sort(indices);

                // Assign smallest characters to smallest indices
                for (int j = 0; j < indices.size(); j++) {
                    result[indices.get(j)] = chars.get(j);
                }
            }
        }

        return new String(result);
    }

    private void dfs(int node, List<Integer>[] graph,
                     boolean[] visited, List<Integer> indices) {

        visited[node] = true;
        indices.add(node);

        for (int neighbor : graph[node]) {

            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited, indices);
            }
        }
    }
}
