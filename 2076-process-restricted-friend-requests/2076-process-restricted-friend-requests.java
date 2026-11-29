class Solution {
    int[] parent;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions,
                                    int[][] requests) {
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0]);
            int v = find(requests[i][1]);

            boolean possible = true;

            if (u != v) {
                for (int[] r : restrictions) {
                    int a = find(r[0]);
                    int b = find(r[1]);

                    if ((a == u && b == v) ||
                        (a == v && b == u)) {
                        possible = false;
                        break;
                    }
                }
            }

            if (possible) {
                parent[u] = v;
            }

            ans[i] = possible;
        }

        return ans;
    }
}