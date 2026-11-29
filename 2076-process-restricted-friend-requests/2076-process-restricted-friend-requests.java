class Solution {

    int[] parent;

    // Find the root of a person
    int find(int x) {

        if (parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }

    // Merge two groups
    void union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootB] = rootA;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        // Initially, every person belongs to their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        // Process each request
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // Already in the same group
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean allowed = true;

            // Check all restrictions
            for (int[] restriction : restrictions) {

                int x = find(restriction[0]);
                int y = find(restriction[1]);

                // Would merging u and v violate this restriction?
                if ((x == rootU && y == rootV) ||
                    (x == rootV && y == rootU)) {

                    allowed = false;
                    break;
                }
            }

            if (allowed) {

                // Accept request
                union(rootU, rootV);
                result[i] = true;

            } else {

                // Reject request
                result[i] = false;
            }
        }

        return result;
    }
}